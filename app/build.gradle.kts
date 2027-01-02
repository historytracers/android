// SPDX-License-Identifier: GPL-3.0-or-later
import java.io.InputStream
import java.util.Properties

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.plugin.compose")
}

// Release signing credentials come from keystore.properties (project root,
// gitignored, keys: ht.store.file, ht.store.password, ht.key.alias,
// ht.key.password) or HT_* environment variables (HT_STORE_FILE,
// HT_STORE_PASSWORD, HT_KEY_ALIAS, HT_KEY_PASSWORD). When absent, the release
// build stays unsigned so bundleRelease still runs for local testing; Play
// Store uploads need a signed bundle.
val keystoreProps = Properties()
val keystorePropsFile = rootProject.file("keystore.properties")
if (keystorePropsFile.exists()) {
    keystorePropsFile.inputStream().use { stream: InputStream -> keystoreProps.load(stream) }
}
fun keystoreProp(name: String): String? =
    (keystoreProps.getProperty(name) ?: System.getenv(name.uppercase().replace('.', '_')))
        ?.takeIf { it.isNotBlank() }
val hasReleaseSigning = keystoreProp("ht.store.file") != null &&
    keystoreProp("ht.store.password") != null &&
    keystoreProp("ht.key.alias") != null &&
    keystoreProp("ht.key.password") != null

// APK and AAB files are named historytracers-<variant>.<apk|aab>.
base {
    archivesName.set("historytracers")
}

android {
    namespace = "com.historytracers.app"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.historytracers.premath"
        minSdk = 26
        targetSdk = 36
        // Google Play only installs a bundle whose versionCode is higher than the one users
        // already have: bump it for every upload.
        versionCode = 14
        versionName = "1.0.10-RC"
    }

    signingConfigs {
        create("release") {
            keystoreProp("ht.store.file")?.let { storeFile = rootProject.file(it) }
            keystoreProp("ht.store.password")?.let { storePassword = it }
            keystoreProp("ht.key.alias")?.let { keyAlias = it }
            keystoreProp("ht.key.password")?.let { keyPassword = it }
        }
    }

    sourceSets {
        getByName("main") {
            assets.directories.addAll(
                listOf("src/main/assets", "../common/src/smartphone")
            )
        }
    }

    buildTypes {
        release {
            // Keep release APKs non-debuggable (scanners flag debuggable builds); debug
            // builds stay debuggable by definition and are never distributed.
            isDebuggable = false
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            signingConfig = if (hasReleaseSigning) signingConfigs.getByName("release") else null
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        compose = true
    }

    testOptions {
        // Robolectric tests read the real lessons and images bundled as assets.
        unitTests.isIncludeAndroidResources = true
    }
}

// --- Play release guard ---
// The release AAB is what Google Play ships to users, so it must be built from exactly
// the merged code: a clean working tree (no uncommitted or untracked files), the
// `common` submodule (lessons JSON) at the commit recorded in the repo, and HEAD equal
// to origin/main. A bundle built from a branch, a stale checkout or an old submodule
// shows users missing classes and old layouts that the emulator build no longer has.
// Run `git fetch origin main` first (the build scripts do it with --release / -DoRelease).
// For a local test bundle only, pass "-Pht.allowUnmergedRelease=true" (quoted in PowerShell).
val allowUnmergedRelease = providers.gradleProperty("ht.allowUnmergedRelease")
    .map { it.toBoolean() }
    .orElse(false)
val repoDir: File = rootProject.projectDir
val verifyReleaseSource = tasks.register("verifyReleaseSource") {
    description = "Fails unless the release bundle is built from a clean origin/main checkout."
    group = "verification"
    // Always run: the git state is not a declared input, so never reuse an earlier result.
    outputs.upToDateWhen { false }
    doNotTrackState("Checks the live git state on every release build.")
    val allow = allowUnmergedRelease
    val dir = repoDir
    doLast {
        fun git(vararg args: String): Pair<Int, String> {
            val process = ProcessBuilder(listOf("git") + args)
                .directory(dir)
                .redirectErrorStream(true)
                .start()
            // trimEnd only: a leading space is meaningful in `git submodule status`.
            val out = process.inputStream.bufferedReader().readText().trimEnd()
            return process.waitFor() to out
        }
        val problems = mutableListOf<String>()
        val (statusCode, status) = git("status", "--porcelain", "--ignore-submodules=none")
        if (statusCode != 0) {
            problems += "git status failed: $status"
        } else if (status.isNotEmpty()) {
            problems += "the working tree has uncommitted or untracked changes:\n$status"
        }
        val (subCode, submodules) = git("submodule", "status", "--recursive")
        if (subCode != 0) {
            problems += "git submodule status failed: $submodules"
        } else {
            submodules.lines().filter { it.isNotBlank() && it[0] != ' ' }.forEach {
                problems += "submodule not at the commit recorded in the repo " +
                    "(run `git submodule update --init --recursive`): $it"
            }
        }
        val (headCode, head) = git("rev-parse", "HEAD")
        val (mainCode, main) = git("rev-parse", "--verify", "--quiet", "origin/main")
        if (headCode != 0 || mainCode != 0) {
            problems += "cannot resolve HEAD or origin/main (run `git fetch origin main`)"
        } else if (head != main) {
            problems += "HEAD ($head) is not origin/main ($main): check out main, " +
                "pull the merged code (`git fetch origin main` + `git checkout main` + " +
                "`git merge --ff-only origin/main`) and build again"
        }
        if (problems.isNotEmpty()) {
            val message = "The release bundle must be built from the merged code " +
                "(origin/main), so users get exactly what was merged:\n- " +
                problems.joinToString("\n- ")
            if (allow.get()) {
                logger.warn("WARNING (ht.allowUnmergedRelease=true, do NOT upload this bundle): $message")
            } else {
                throw GradleException(
                    "$message\n(For a local test bundle that will not be uploaded, pass " +
                        "-Pht.allowUnmergedRelease=true.)"
                )
            }
        } else {
            logger.lifecycle("Release source verified: clean origin/main at $head")
        }
    }
}
// The automated tests (app/src/test) run only here, when a new release is made: a failing
// test stops the bundle. Debug builds never run them.
tasks.matching { it.name == "bundleRelease" }.configureEach {
    dependsOn(verifyReleaseSource, "testDebugUnitTest")
}
// Check first, so a wrong checkout or a failing test stops before the long R8 build.
tasks.matching { it.name == "testDebugUnitTest" }.configureEach {
    mustRunAfter(verifyReleaseSource)
}
tasks.matching { it.name == "preReleaseBuild" }.configureEach {
    mustRunAfter(verifyReleaseSource, "testDebugUnitTest")
}

dependencies {
    implementation(project(":common"))

    implementation(platform("androidx.compose:compose-bom:2024.01.00"))
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.7.0")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0")
    implementation("androidx.activity:activity-compose:1.8.2")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-extended")
    implementation("androidx.navigation:navigation-compose:2.7.6")
    implementation("androidx.datastore:datastore-preferences:1.0.0")
    implementation("androidx.work:work-runtime-ktx:2.9.1")

    implementation("com.google.code.gson:gson:2.15.0")
    implementation("com.google.android.gms:play-services-auth:21.6.0")
    implementation("io.coil-kt:coil-compose:2.7.0")
    implementation("androidx.webkit:webkit:1.8.0")
    implementation("androidx.exifinterface:exifinterface:1.4.2")

    debugImplementation("androidx.compose.ui:ui-tooling")

    // Local tests (app/src/test): they run on the computer, without a phone or emulator.
    testImplementation("junit:junit:4.13.2")
    testImplementation("org.robolectric:robolectric:4.19")
    testImplementation(platform("androidx.compose:compose-bom:2024.01.00"))
    testImplementation("androidx.compose.ui:ui-test-junit4")
    // DataStore 1.0.0, used by the app, cannot replace its file when it runs on Windows
    // (Android is not affected), so the local tests use a version that can.
    testImplementation("androidx.datastore:datastore-preferences:1.1.7")
    // Declares the empty activity that the Compose tests draw in; debug builds only.
    debugImplementation("androidx.compose.ui:ui-test-manifest")
}

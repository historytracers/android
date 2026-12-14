#!/bin/bash

set -eo pipefail

# SPDX-License-Identifier: GPL-3.0-or-later

# History Tracers Android - cross-platform build script

SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"
cd "$SCRIPT_DIR"

# --- Arguments ---
# (default)  build only the debug APK, used to install and debug on a device or
#            emulator (install-apk.sh).
# --release  build only the release sent to Google Play: the signed release AAB
#            (Play Bundle format), staged with the R8 mapping in app/release/.
DO_RELEASE=0
for arg in "$@"; do
    case "$arg" in
        --release)
            DO_RELEASE=1
            ;;
        -h|--help)
            echo "Usage: $0 [--release]"
            echo "  (default)  build the debug APK (install and debug on a device or emulator)"
            echo "  --release  build and stage the signed release AAB for Google Play"
            exit 0
            ;;
        *)
            echo "ERROR: unknown argument: $arg (use --help)" >&2
            exit 1
            ;;
    esac
done

# --- Platform detection ---
case "$(uname -s)" in
    Linux)
        PLATFORM="linux"
        ;;
    Darwin)
        PLATFORM="darwin"
        ;;
    CYGWIN*|MINGW*|MSYS*)
        PLATFORM="msys2"
        # MSYS2 path conversion breaks Gradle's Java classpath arguments
        export MSYS2_ARG_CONV_EXCL="*"
        ;;
    *)
        echo "Unknown platform: $(uname -s)"
        exit 1
        ;;
esac
echo "=== Platform: $PLATFORM ==="

# --- JDK detection (need 17+) ---
find_jdk() {
    # Strategy 1: JAVA_HOME already set correctly
    if [ -n "$JAVA_HOME" ]; then
        local jh
        jh="$(cygpath -u "$JAVA_HOME" 2>/dev/null || echo "$JAVA_HOME")"
        if [ -x "$jh/bin/javac" ]; then
            export JAVA_HOME="$jh"
            return 0
        fi
    fi

    # Strategy 2: Scan well-known base directories for any JDK
    for base in \
        "/c/Program Files/Java" \
        "/c/Program Files/Eclipse Adoptium" \
        "/c/Program Files/Amazon Corretto" \
        "/usr/lib/jvm" \
        "/usr/local/opt" \
        "/mingw64/lib/jvm"; do
        if [ -d "$base" ]; then
            for jdk in "$base"/*/; do
                if [ -d "$jdk" ] && [ -x "${jdk}bin/javac" ]; then
                    export JAVA_HOME="${jdk%/}"
                    return 0
                fi
            done
        fi
    done

    # Strategy 3: Hardcoded specific paths
    for cand in \
        "/usr/lib/jvm/java-17-openjdk" \
        "/usr/lib/jvm/java-17" \
        "/usr/lib/jvm/java-21-openjdk" \
        "/usr/lib/jvm/java-21" \
        "/usr/lib/jvm/default-java" \
        "/usr/local/opt/openjdk@17" \
        "/usr/local/opt/openjdk@21"; do
        if [ -x "$cand/bin/javac" ]; then
            export JAVA_HOME="$cand"
            return 0
        fi
    done

    # Strategy 4: JDK on PATH (via java -> javac parent dir)
    if command -v java &> /dev/null; then
        local java_exe
        java_exe="$(command -v java)"
        if command -v readlink &> /dev/null; then
            java_exe="$(readlink -f "$java_exe" 2>/dev/null || echo "$java_exe")"
        fi
        local jdk_path
        jdk_path="$(cd "$(dirname "$java_exe")/.." && pwd -P 2>/dev/null || true)"
        if [ -n "$jdk_path" ] && [ -x "$jdk_path/bin/javac" ]; then
            local ver
            ver=$("$jdk_path/bin/java" -version 2>&1 | awk -F[\".] '/version/{print $2}')
            if [ -n "$ver" ] && [ "$ver" -ge 17 ] 2>/dev/null; then
                export JAVA_HOME="$jdk_path"
                return 0
            fi
        fi
    fi

    return 1
}

if ! find_jdk; then
    echo "ERROR: JDK 17+ not found. Set JAVA_HOME or install a JDK."
    echo ""
    echo "Example:"
    echo "  export JAVA_HOME=\"/c/Program Files/Java/jdk-26.0.1\""
    echo ""
    echo "To locate your JDK, run: ls -d '/c/Program Files/Java/jdk-'*"
    exit 1
fi
echo "=== JDK found: $JAVA_HOME ==="

# --- Android SDK detection ---
find_android_sdk() {
    # Strategy 1: ANDROID_HOME / ANDROID_SDK_ROOT already set
    for var in ANDROID_HOME ANDROID_SDK_ROOT; do
        if [ -n "${!var}" ]; then
            local sdk
            sdk="$(cygpath -u "${!var}" 2>/dev/null || echo "${!var}")"
            if [ -d "$sdk" ]; then
                export ANDROID_HOME="$sdk"
                return 0
            fi
        fi
    done

    # Strategy 2: Check exact known SDK paths directly
    for sdk in \
        "/c/Program Files/Android/Sdk" \
        "/c/Users/$USER/AppData/Local/Android/Sdk" \
        "/c/Users/$USER/AppData/Local/Android/sdk" \
        "$HOME/Android/Sdk"; do
        if [ -d "$sdk" ]; then
            export ANDROID_HOME="$sdk"
            return 0
        fi
    done

    # Strategy 3: Scan base directories for any SDK
    for base in \
        "/c/Program Files/Android" \
        "/c/Users/$USER/AppData/Local/Android" \
        "$HOME/Android" \
        "/usr/lib/android-sdk" \
        "/opt/android-sdk" \
        "/usr/local/opt/android-sdk"; do
        if [ -d "$base" ]; then
            for cand in "$base"/*/; do
                for marker in "platforms" "platform-tools" "build-tools" "cmdline-tools" "tools"; do
                    if [ -d "${cand}${marker}" ]; then
                        export ANDROID_HOME="${cand%/}"
                        return 0
                    fi
                done
            done
        fi
    done

    # Strategy 4: Android Studio might bundle SDK inside its dir
    for studio in \
        "/c/Program Files/Android/Android Studio"* \
        "/c/Program Files/Android Studio"* \
        "$HOME/AppData/Local/Android/android-studio"*; do
        if [ -d "$studio" ]; then
            for sub in "sdk" "Sdk" "SDK"; do
                local cand="${studio}/${sub}"
                if [ -d "$cand" ]; then
                    for marker in "platforms" "platform-tools" "build-tools" "cmdline-tools" "tools"; do
                        if [ -d "${cand}/${marker}" ]; then
                            export ANDROID_HOME="$cand"
                            return 0
                        fi
                    done
                fi
            done
        fi
    done

    return 1
}

if ! find_android_sdk; then
    echo "ERROR: Android SDK not found. Set ANDROID_HOME or install the SDK."
    echo ""
    echo "  export ANDROID_HOME=\"/c/Users/$USER/AppData/Local/Android/Sdk\""
    echo ""
    ls -d "/c/Program Files/Android"/*/ "/c/Users/$USER/AppData/Local/Android"/*/ "$HOME/Android"/*/ 2>/dev/null || echo "(no candidates found in searched locations)"
    exit 1
fi
echo "=== Android SDK found: $ANDROID_HOME ==="

# --- Check for Gradle wrapper ---
if [ ! -f "$SCRIPT_DIR/gradle/wrapper/gradle-wrapper.jar" ]; then
    echo "=== Generating Gradle wrapper... ==="
    GRADLE_CMD=""
    if command -v gradle &> /dev/null; then
        GRADLE_CMD="gradle"
    elif [ -f "/c/gradle/bin/gradle" ]; then
        GRADLE_CMD="/c/gradle/bin/gradle"
    elif [ -f "/c/Users/$USER/gradle/bin/gradle" ]; then
        GRADLE_CMD="/c/Users/$USER/gradle/bin/gradle"
    fi
    if [ -n "$GRADLE_CMD" ]; then
        "$GRADLE_CMD" wrapper --gradle-version 9.4.1 --project-dir "$SCRIPT_DIR"
    else
        echo "ERROR: Gradle not installed and no wrapper JAR found."
        echo "Run 'gradle wrapper' manually or open the project in Android Studio."
        exit 1
    fi
fi

# --- Release signing check ---
# Play Console only accepts a signed bundle. This mirrors app/build.gradle.kts exactly:
# each property comes from keystore.properties when that key is present there (a blank
# value counts as missing and does NOT fall back), and from its HT_* environment variable
# only when the key is absent. Staging therefore happens only when Gradle will sign.
resolve_signing_prop() {
    local key="$1" env_var="$2" props_file="$3"
    local pattern="^[[:space:]]*${key//./\\.}[[:space:]]*[=:]"
    if [ -f "$props_file" ] && grep -qE "$pattern" "$props_file"; then
        grep -E "$pattern" "$props_file" | tail -n 1 \
            | sed -E 's/^[[:space:]]*[^=:]+[[:space:]]*[=:][[:space:]]*//'
        return 0
    fi
    printf '%s' "${!env_var:-}"
}

has_release_signing() {
    local props_file="$SCRIPT_DIR/keystore.properties"
    local spec value
    for spec in "ht.store.file:HT_STORE_FILE" "ht.store.password:HT_STORE_PASSWORD" \
        "ht.key.alias:HT_KEY_ALIAS" "ht.key.password:HT_KEY_PASSWORD"; do
        value="$(resolve_signing_prop "${spec%%:*}" "${spec#*:}" "$props_file")"
        if [ -z "$value" ]; then
            return 1
        fi
    done
    return 0
}

# --- Build ---
# The default run builds only the debug APK (local install via install-apk.sh).
# With --release it builds only the release AAB for Google Play and stages it.
BUILD_TASKS="assembleDebug"
BUILD_TYPE="debug"
APK_DIR="app/build/outputs/apk/debug/"
if [ "$DO_RELEASE" -eq 1 ]; then
    BUILD_TASKS="bundleRelease"
    BUILD_TYPE="release"
fi
# Version this run generates, read from app/build.gradle.kts.
gradle_value() {
    sed -nE "s/^[[:space:]]*$1[[:space:]]*=[[:space:]]*\"?([^\"]*)\"?[[:space:]]*$/\1/p" \
        app/build.gradle.kts | head -n 1
}
VERSION_NAME="$(gradle_value versionName)"
VERSION_CODE="$(gradle_value versionCode)"
print_version() {
    echo "=== Version generated ($BUILD_TYPE): $VERSION_NAME (versionCode $VERSION_CODE) ==="
}
GRADLE_AAB="app/build/outputs/bundle/release/historytracers-release.aab"
MAPPING_FILE="app/build/outputs/mapping/release/mapping.txt"
RELEASE_DIR="app/release"
RELEASE_AAB="$RELEASE_DIR/historytracers-release.aab"
RELEASE_MAPPING="$RELEASE_DIR/mapping.txt"
RELEASE_INFO="$RELEASE_DIR/BUILD-INFO.txt"
if [ "$DO_RELEASE" -eq 1 ]; then
    # Never leave an older bundle where it could be uploaded by mistake: remove it
    # before building, so app/release/ only ever holds the bundle of this run.
    rm -f "$RELEASE_AAB" "$RELEASE_MAPPING" "$RELEASE_INFO"
    # The Gradle guard (verifyReleaseSource) compares HEAD with origin/main, so refresh it.
    echo "=== Fetching origin/main to verify the release is the merged code... ==="
    if ! git fetch --quiet origin main; then
        echo "ERROR: git fetch origin main failed; cannot verify the release source." >&2
        exit 1
    fi
fi
# shellcheck disable=SC2086
echo "=== Building Android app ($BUILD_TASKS)... ==="
"$SCRIPT_DIR/gradlew" $BUILD_TASKS
echo "=== Build complete ==="
if [ "$DO_RELEASE" -eq 0 ]; then
    echo "APK location (debug, local install): $APK_DIR"
    echo "Release AAB for Google Play skipped (pass --release to build and stage it)."
    print_version
    exit 0
fi
echo "AAB location (release, Gradle output): $GRADLE_AAB"
if [ ! -f "$GRADLE_AAB" ]; then
    echo "WARNING: release AAB not found at $GRADLE_AAB; nothing staged in $RELEASE_DIR." >&2
elif has_release_signing; then
    mkdir -p "$RELEASE_DIR"
    cp -f "$GRADLE_AAB" "$RELEASE_AAB"
    echo "AAB staged (Play Store upload): $RELEASE_AAB"
    {
        echo "built: $(date -u +%Y-%m-%dT%H:%M:%SZ)"
        echo "commit: $(git rev-parse HEAD)"
        echo "common: $(git -C common rev-parse HEAD)"
        grep -E '^[[:space:]]*version(Code|Name)[[:space:]]*=' app/build.gradle.kts | sed -E 's/^[[:space:]]+//'
    } > "$RELEASE_INFO"
    echo "Build info (what this bundle contains): $RELEASE_INFO"
    if [ -f "$MAPPING_FILE" ]; then
        cp -f "$MAPPING_FILE" "$RELEASE_MAPPING"
        echo "R8 mapping staged (deobfuscation file): $RELEASE_MAPPING"
    else
        echo "WARNING: R8 mapping not found at $MAPPING_FILE; upload without a mapping file." >&2
    fi
else
    echo "WARNING: release signing credentials not found (keystore.properties or HT_* env vars)." >&2
    echo "WARNING: the release AAB is UNSIGNED, so it was not staged in $RELEASE_DIR." >&2
    echo "WARNING: create keystore.properties (ht.store.file, ht.store.password, ht.key.alias, ht.key.password) to sign it." >&2
fi
print_version

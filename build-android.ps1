# SPDX-License-Identifier: GPL-3.0-or-later

# History Tracers Android - cross-platform build script for Windows

# -Release    build the release APK instead of the debug APK and AAB.
# -DoRelease  also build the signed release AAB (Play Bundle format) and stage it,
#             with the R8 mapping, in app\release\ for the Google Play upload. It is
#             only allowed from a clean checkout of origin/main (verifyReleaseSource
#             in app/build.gradle.kts), so users always get exactly the merged code.
param(
    [switch]$Release,
    [switch]$DoRelease
)

$ScriptDir = Split-Path -Parent $MyInvocation.MyCommand.Definition
Set-Location -LiteralPath $ScriptDir

Write-Output "=== Platform: windows ==="

# --- JDK detection (need 17+) ---
function Get-JdkMajorVersion([string]$jdkHome) {
    $javac = Join-Path $jdkHome "bin\javac.exe"
    if (-not (Test-Path -LiteralPath $javac)) { return 0 }
    $output = & $javac -version 2>&1 | Out-String
    if ($output -match 'javac\s+(\d+)') { return [int]$matches[1] }
    return 0
}

$jdkFound = $false
if ($env:JAVA_HOME -and (Test-Path "$env:JAVA_HOME/bin/javac.exe")) {
    $jdkFound = $true
}
if (-not $jdkFound) {
    # Scan JDK install roots for any version (17+), not just the exact
    # jdk-17/jdk-21 folders, so newer JDKs are picked up automatically.
    $jdkRoots = @(
        "${env:ProgramFiles}\Java",
        "${env:ProgramFiles}\Eclipse Adoptium",
        "${env:ProgramFiles}\Amazon Corretto",
        "${env:ProgramFiles}\Microsoft",
        "$env:LOCALAPPDATA\Programs\Eclipse Adoptium"
    )
    $jdkDirs = @()
    foreach ($root in $jdkRoots) {
        $jdkDirs += Get-ChildItem -Path $root -Directory -ErrorAction SilentlyContinue
    }
    # Android Studio's bundled JetBrains Runtime is a full JDK too.
    $jbr = Get-Item -LiteralPath "${env:ProgramFiles}\Android\Android Studio\jbr" -ErrorAction SilentlyContinue
    if ($jbr) { $jdkDirs += $jbr }
    foreach ($p in $jdkDirs) {
        if ((Get-JdkMajorVersion $p.FullName) -ge 17) {
            $env:JAVA_HOME = $p.FullName
            $jdkFound = $true
            break
        }
    }
}

if (-not $jdkFound) {
    Write-Error "JDK 17+ not found. Set JAVA_HOME or install a JDK."
    exit 1
}
Write-Output "=== JDK found: $env:JAVA_HOME ==="

# --- Android SDK detection ---
$sdkFound = $false
if ($env:ANDROID_HOME -and (Test-Path $env:ANDROID_HOME)) {
    $sdkFound = $true
}
if (-not $sdkFound -and $env:ANDROID_SDK_ROOT -and (Test-Path $env:ANDROID_SDK_ROOT)) {
    $env:ANDROID_HOME = $env:ANDROID_SDK_ROOT
    $sdkFound = $true
}
if (-not $sdkFound) {
    $candidates = @(
        "$env:LOCALAPPDATA\Android\Sdk",
        "${env:ProgramFiles}\Android\Sdk",
        "C:\Android\Sdk"
    )
    foreach ($cand in $candidates) {
        if (Test-Path $cand) {
            $env:ANDROID_HOME = $cand
            $sdkFound = $true
            break
        }
    }
}

if (-not $sdkFound) {
    Write-Error "Android SDK not found. Set ANDROID_HOME or install the SDK."
    exit 1
}
Write-Output "=== Android SDK found: $env:ANDROID_HOME ==="

# --- Gradle wrapper ---
$wrapperJar = "$ScriptDir\gradle\wrapper\gradle-wrapper.jar"
if (-not (Test-Path $wrapperJar)) {
    Write-Output "=== Generating Gradle wrapper... ==="
    $gradlePath = $null
    $gradleCmd = Get-Command gradle -ErrorAction SilentlyContinue
    if ($gradleCmd) {
        $gradlePath = "gradle"
    } elseif (Test-Path "C:\gradle\bin\gradle.bat") {
        $gradlePath = "C:\gradle\bin\gradle.bat"
    } elseif (Test-Path "$env:USERPROFILE\gradle\bin\gradle.bat") {
        $gradlePath = "$env:USERPROFILE\gradle\bin\gradle.bat"
    }
    if ($gradlePath) {
        & $gradlePath wrapper --gradle-version 9.4.1 --project-dir "$ScriptDir"
        if (-not $?) { exit 1 }
    } else {
        Write-Error "Gradle not installed and no wrapper JAR found."
        Write-Error "Run 'gradle wrapper' manually or open the project in Android Studio."
        exit 1
    }
}

# --- Release signing check ---
# Play Console only accepts a signed bundle. This mirrors app/build.gradle.kts exactly:
# each property comes from keystore.properties when that key is present there (a blank
# value counts as missing and does NOT fall back), and from its HT_* environment variable
# only when the key is absent. Staging therefore happens only when Gradle will sign.
function Test-ReleaseSigning {
    $propsFile = Join-Path $ScriptDir "keystore.properties"
    $props = @{}
    if (Test-Path -LiteralPath $propsFile) {
        foreach ($line in Get-Content -LiteralPath $propsFile) {
            if ($line -match '^\s*([^=:#]+?)\s*[=:]\s*(.*)$') {
                $props[$matches[1].Trim()] = $matches[2].Trim()
            }
        }
    }
    foreach ($key in "ht.store.file", "ht.store.password", "ht.key.alias", "ht.key.password") {
        $value = if ($props.ContainsKey($key)) {
            $props[$key]
        } else {
            [Environment]::GetEnvironmentVariable($key.ToUpperInvariant().Replace('.', '_'))
        }
        if ([string]::IsNullOrWhiteSpace($value)) { return $false }
    }
    return $true
}

# --- Build ---
# The default run builds the debug APK (local install via install-apk.ps1) and the
# debug AAB. The release AAB for Google Play is built and staged only with -DoRelease.
$buildTasks = @("assembleDebug", "bundleDebug")
$apkDir = "app\build\outputs\apk\debug\"
$aabFile = "app\build\outputs\bundle\debug\historytracers-debug.aab"
if ($Release) {
    $buildTasks = @("assembleRelease")
    $apkDir = "app\build\outputs\apk\release\"
}
if ($DoRelease) {
    $buildTasks += "bundleRelease"
}
$gradleAab = "app\build\outputs\bundle\release\historytracers-release.aab"
$mappingFile = "app\build\outputs\mapping\release\mapping.txt"
$releaseDir = "app\release"
$releaseAab = Join-Path $releaseDir "historytracers-release.aab"
$releaseMapping = Join-Path $releaseDir "mapping.txt"
$releaseInfo = Join-Path $releaseDir "BUILD-INFO.txt"
if ($DoRelease) {
    # Never leave an older bundle where it could be uploaded by mistake: remove it
    # before building, so app\release\ only ever holds the bundle of this run.
    foreach ($stale in $releaseAab, $releaseMapping, $releaseInfo) {
        if (Test-Path -LiteralPath $stale) { Remove-Item -LiteralPath $stale -Force }
    }
    # The Gradle guard (verifyReleaseSource) compares HEAD with origin/main, so refresh it.
    Write-Output "=== Fetching origin/main to verify the release is the merged code... ==="
    & git fetch --quiet origin main
    if ($LASTEXITCODE -ne 0) {
        Write-Error "git fetch origin main failed; cannot verify the release source."
        exit 1
    }
}
Write-Output "=== Building Android app ($($buildTasks -join ' '))... ==="
& "$ScriptDir\gradlew.bat" $buildTasks
if ($?) {
    Write-Output "=== Build complete ==="
    Write-Output "APK location (local install): $apkDir"
    if (-not $Release) {
        Write-Output "AAB location (debug): $aabFile"
    }
    if (-not $DoRelease) {
        Write-Output "Release AAB for Google Play skipped (pass -DoRelease to build and stage it)."
        exit 0
    }
    Write-Output "AAB location (release, Gradle output): $gradleAab"
    if (-not (Test-Path -LiteralPath $gradleAab)) {
        Write-Warning "Release AAB not found at $gradleAab; nothing staged in $releaseDir."
    } elseif (Test-ReleaseSigning) {
        try {
            New-Item -ItemType Directory -Path $releaseDir -Force -ErrorAction Stop | Out-Null
            Copy-Item -LiteralPath $gradleAab -Destination $releaseAab -Force -ErrorAction Stop
            Write-Output "AAB staged (Play Store upload): $releaseAab"
            $versionLines = Select-String -LiteralPath "app\build.gradle.kts" -Pattern '^\s*version(Code|Name)\s*=' |
                ForEach-Object { $_.Line.Trim() }
            $info = @(
                "built: $((Get-Date).ToUniversalTime().ToString('yyyy-MM-ddTHH:mm:ssZ'))",
                "commit: $(& git rev-parse HEAD)",
                "common: $(& git -C common rev-parse HEAD)"
            ) + $versionLines
            # LF line endings, no BOM (repo rule).
            [System.IO.File]::WriteAllText((Join-Path $ScriptDir $releaseInfo), (($info -join "`n") + "`n"))
            Write-Output "Build info (what this bundle contains): $releaseInfo"
            if (Test-Path -LiteralPath $mappingFile) {
                Copy-Item -LiteralPath $mappingFile -Destination $releaseMapping -Force -ErrorAction Stop
                Write-Output "R8 mapping staged (deobfuscation file): $releaseMapping"
            } else {
                Write-Warning "R8 mapping not found at $mappingFile; upload without a mapping file."
            }
        } catch {
            Write-Error "Failed to stage the release artifacts in $releaseDir`: $_"
            exit 1
        }
    } else {
        Write-Warning "Release signing credentials not found (keystore.properties or HT_* env vars)."
        Write-Warning "The release AAB is UNSIGNED, so it was not staged in $releaseDir."
        Write-Warning "Create keystore.properties (ht.store.file, ht.store.password, ht.key.alias, ht.key.password) to sign it."
    }
} else {
    exit 1
}

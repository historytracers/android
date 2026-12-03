// SPDX-License-Identifier: GPL-3.0-or-later
plugins {
    id("com.android.application") version "9.5.3" apply false
    id("com.android.library") version "9.5.3" apply false
    id("org.jetbrains.kotlin.plugin.compose") version "2.5.0" apply false
    id("idea")
}

// Keep local tool state (Node packages of the assistant plugin, cron/scheduled
// task files) out of the IDE module, so Inspect Code and the annotators do not
// analyze third-party sources such as .mimocode/node_modules.
idea {
    module {
        excludeDirs = excludeDirs + file(".mimocode")
    }
}

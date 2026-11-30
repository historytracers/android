# SPDX-License-Identifier: GPL-3.0-or-later
# Gson
-keepattributes Signature
-keepattributes *Annotation*
-keep class com.historytracers.common.** { *; }
-keep class com.google.gson.** { *; }
# Quipu practice state is stored (and synced to Drive) as Gson JSON by reflection: keep
# field names stable across releases and generic List types resolvable.
-keep class com.historytracers.app.ui.screens.QuipuSavedState { *; }
-keep class com.historytracers.app.ui.screens.QuipuSavedString { *; }

// Top-level build file where you can add configuration options common to all sub-projects/modules.

plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false

    // ✅ Correct Firebase / Google Services plugin
    id("com.google.gms.google-services") version "4.4.4" apply false
    alias(libs.plugins.kotlin.compose) apply false
}

// ✅ The "classpath" line you had before is not needed in Kotlin DSL with plugin aliases
// ❌ REMOVE THIS: classpath("com.google.gms:google-services:4.4.2")

plugins {
    // The Android Gradle plugin 9 compiles Kotlin itself (no org.jetbrains.kotlin.android); its Kotlin is the one below.
    id("com.android.application") version "9.5.3" apply false
    id("org.jetbrains.kotlin.jvm") version "2.5.0" apply false
    id("org.jetbrains.kotlin.plugin.compose") version "2.5.0" apply false
}

plugins {
    id("com.android.library").version("8.5.1").apply(false)
    kotlin("android").version("2.2.10").apply(false)
    id("org.jetbrains.kotlinx.kover").version("0.9.8").apply(false)
    id("com.vanniktech.maven.publish").version("0.29.0").apply(false)

    // Applied conditionally in provider/build.gradle.kts. See the `sigstore` property.
    id("dev.sigstore.sign").version("2.4.0").apply(false)
}

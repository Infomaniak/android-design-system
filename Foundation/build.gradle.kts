import org.gradle.language.jvm.tasks.ProcessResources

plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.android.kotlin.multiplatform.library)
    alias(libs.plugins.compose.compiler)
    id("com.infomaniak.designsystem.convention.android")
    id("com.infomaniak.designsystem.convention.compose.multiplatform.library")
    id("com.infomaniak.designsystem.convention.publishing")
}

kotlin {
    android {
        namespace = "com.infomaniak.designsystem.core"
        androidResources { enable = true }
    }

    sourceSets {
        commonMain.dependencies {
            implementation(project(":PrimitiveTokens"))
        }
    }
}

tasks.named<ProcessResources>("jvmProcessResources") {
    from("src/androidMain/res/font")
}

import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinVersion

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidLibrary)
    kotlin("native.cocoapods")
    id("kotlinx-serialization")
    id("app.cash.sqldelight") version "2.0.1"
    id("co.touchlab.skie") version "0.10.2"
}

kotlin {
    androidTarget {
        tasks.withType(org.jetbrains.kotlin.gradle.tasks.KotlinCompile::class).all {
            compilerOptions {
                jvmTarget.set(JvmTarget.JVM_1_8) // Or your desired JVM target version
                apiVersion.set(KotlinVersion.KOTLIN_2_1) // Or your desired API version
                languageVersion.set(KotlinVersion.KOTLIN_2_1) // Or your desired language version
                // Add other Kotlin compiler options as needed
            }
        }
    }
    
    listOf(
        iosX64(),
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "MultiPlatformLibrary"
            isStatic = true
        }
    }

    cocoapods {
        summary = "Some description for the Shared Module"
        homepage = "Link to the Shared Module homepage"
        version = "1.0"
        ios.deploymentTarget = "14.1"
        podfile = project.file("../iosApp/Podfile")
        framework {
            baseName = "MultiPlatformLibrary"
            export("dev.icerock.moko:mvvm-core:0.16.1")
            export("dev.icerock.moko:mvvm-flow:0.16.1")
        }
    }
    
    sourceSets {
        commonMain.dependencies {
            // put your Multiplatform dependencies here
            val commonMain by getting {
                dependencies {
                    dependencies {
                        /* other implementations */
                        implementation(libs.stately.common)
                        implementation(libs.stately.collections)
                        implementation(libs.stately.concurrency)
                        implementation(libs.stately.isolate)
                    }
                    configurations.all {
                        exclude(group = "co.touchlab", module = "stately-strict-jvm")
                    }
                    implementation(libs.ktor.client.core)
                    implementation(libs.kotlinx.coroutines.core)
                    implementation(libs.kotlinx.serialization.json)
                    implementation(libs.ktor.client.content.negotiation)
                    implementation(libs.ktor.serialization.kotlinx.json)
                    api(libs.mvvm.core)
                    api(libs.mvvm.flow)
                    implementation(libs.koin.core)
                    implementation(libs.kotlinx.datetime)
                    implementation(libs.coroutines.extensions)
                }
            }
            val commonTest by getting {
                dependencies {
                    implementation(kotlin("test"))
                }
            }
            val androidMain by getting {
                dependencies {
                    implementation(libs.ktor.client.okhttp)
                    implementation(libs.koin.android)
                    implementation(libs.android.driver)
                }
            }
            val iosX64Main by getting
            val iosArm64Main by getting
            val iosSimulatorArm64Main by getting
            val iosMain by creating {
                dependsOn(commonMain)
                iosX64Main.dependsOn(this)
                iosArm64Main.dependsOn(this)
                iosSimulatorArm64Main.dependsOn(this)
                dependencies {
                    implementation(libs.ktor.client.darwin)
                    implementation(libs.native.driver)
                }
            }
        }
    }
}

android {
    namespace = "org.example.my.project.shared"
    compileSdk = libs.versions.android.compileSdk.get().toInt()
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    compileSdk = 35
    defaultConfig {
        minSdk = libs.versions.android.minSdk.get().toInt()
    }
}

sqldelight {
    databases {
        create("AppDatabase") {
            packageName.set("com.debanshu.animax")
        }
    }
}



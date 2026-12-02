plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    signingConfigs {
        create("vcore") {
            storeFile = file("vcore.jks")
            storePassword = "234y7229ujd2yr23r"
            keyAlias = "vcore"
            keyPassword = "234y7229ujd2yr23r"
        }
        create("release") {
            val keystoreFile = System.getenv("KEYSTORE_FILE")
                ?: (project.findProperty("KEYSTORE_FILE") as String?)
            if (!keystoreFile.isNullOrBlank() && file(keystoreFile).exists()) {
                storeFile = file(keystoreFile)
                storePassword = System.getenv("KEYSTORE_PASSWORD")
                    ?: (project.findProperty("KEYSTORE_PASSWORD") as String? ?: "")
                keyAlias = System.getenv("KEY_ALIAS")
                    ?: (project.findProperty("KEY_ALIAS") as String? ?: "")
                keyPassword = System.getenv("KEY_PASSWORD")
                    ?: (project.findProperty("KEY_PASSWORD") as String? ?: "")
                enableV1Signing = true
                enableV2Signing = true
                enableV3Signing = true
            }
        }
    }
    ndkVersion = (rootProject.ext["ndkVersion"] as String)
    namespace = (rootProject.ext["packagename"] as String)
    compileSdk = (rootProject.ext["compileSdk"] as Int)
    defaultConfig {
        javaCompileOptions {
            annotationProcessorOptions {
                argument("includeCompileClasspath", "false")
            }
        }

        applicationId = (rootProject.ext["appid"] as String)
        minSdk = 28
        //noinspection ExpiredTargetSdkVersion
        targetSdk = (rootProject.ext["targetSdk"] as Int)
        versionCode = (rootProject.ext["versioncode"] as Int)
        versionName = (rootProject.ext["appversion"] as String)
        vectorDrawables {
            useSupportLibrary = true
        }
        multiDexEnabled = false
    }
    buildTypes {
        release {
            val releaseConfig = signingConfigs.getByName("release")
            signingConfig = if (releaseConfig.storeFile != null) {
                releaseConfig
            } else {
                signingConfigs.getByName("vcore")
            }
            isMinifyEnabled = false // not tested yet
            isJniDebuggable = false
            isDebuggable = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
        debug {
            signingConfigs.getByName("debug") {
                enableV1Signing = true
                enableV2Signing = true
                enableV3Signing = true
            }
            isJniDebuggable = true
            isDebuggable = true
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }

    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
    buildFeatures{
        buildConfig = true
        viewBinding = true

    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }

    buildFeatures {
        aidl = true
        prefab = true
        viewBinding = true
    }

    testOptions {
        unitTests.isReturnDefaultValues = true
    }

    lint {
        checkReleaseBuilds = false
        sarifReport = true
        disable += setOf("ExpiredTargetSdkVersion")
    }
    

    val onlyAbi = project.findProperty("onlyAbi")?.toString()
    splits {
        abi {
            isEnable = true
            reset()
            if (!onlyAbi.isNullOrBlank()) {
                include(onlyAbi)
            } else {
                include("arm64-v8a")
            }
            isUniversalApk = false
        }
    }
}

val ktxversion = rootProject.ext["ktx_version"] as String
val stdlib_version = rootProject.ext["stdlib_version"] as String
val googlematerial = rootProject.ext["googlematerial"] as String

dependencies {
    val libsTree = fileTree("libs").include("*.jar", "*.aar")
    implementation(libsTree)

    implementation(project(":Bcore"))
    implementation("androidx.core:core-ktx:$ktxversion")
    //noinspection GradleDependency
    implementation("org.jetbrains.kotlin:kotlin-stdlib-jdk7:$stdlib_version")
    implementation("androidx.appcompat:appcompat") {
        exclude(group = "com.android.support", module = "support-compat")
    }
    // implementation("androidx.appcompat:appcompat:$appcompat")
    implementation("com.google.android.material:material:$googlematerial")

    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation("androidx.recyclerview:recyclerview:1.3.2")
    implementation("androidx.viewpager2:viewpager2:1.0.0")
    implementation("androidx.activity:activity-ktx:1.8.2")
    implementation("androidx.fragment:fragment-ktx:1.6.2")
    implementation("androidx.preference:preference-ktx:1.2.1")

    // Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.1")

    // ViewModel, LiveData, Lifecycle
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.7.0")
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.7.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.7.0")

    // Third-party libraries
    implementation("com.tbuonomo:dotsindicator:4.3")
    implementation("com.afollestad.material-dialogs:core:3.3.0")
    implementation("com.afollestad.material-dialogs:input:3.3.0")
//    implementation("com.github.nukc:StateView:v2.1.1")
    implementation("com.github.Ferfalk:SimpleSearchView:0.2.1")
    implementation("com.github.Othershe:CornerLabelView:1.0.0")

    // osmdroid
    implementation("org.osmdroid:osmdroid-android:6.1.18")

    // Adapter
    implementation("com.gitee.cbfg5210:RVAdapter:0.3.7")

    testImplementation("junit:junit:4.13.2")
}
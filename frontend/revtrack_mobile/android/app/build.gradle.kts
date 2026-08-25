import java.util.Properties

// Secrets de signature de la version release. Ils vivent dans android/key.properties,
// exclu par .gitignore, et pointent vers un keystore range hors du depot.
//
// Si le fichier est absent -- clone frais, poste d'un autre developpeur, CI sans
// secrets -- on retombe sur la signature debug plus bas, de sorte que le projet
// compile toujours. Un APK ainsi signe est utilisable pour tester, jamais pour
// publier.
val proprietesSignature = Properties()
val fichierSignature = rootProject.file("key.properties")
if (fichierSignature.exists()) {
    fichierSignature.inputStream().use { proprietesSignature.load(it) }
}
val signatureDisponible = proprietesSignature.getProperty("storeFile") != null

plugins {
    id("com.android.application")
    id("kotlin-android")
    // The Flutter Gradle Plugin must be applied after the Android and Kotlin Gradle plugins.
    id("dev.flutter.flutter-gradle-plugin")
}

android {
    namespace = "com.ntechconsulting.revtrack_mobile"
    compileSdk = flutter.compileSdkVersion
    ndkVersion = flutter.ndkVersion

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = JavaVersion.VERSION_17.toString()
    }

    defaultConfig {
        // TODO: Specify your own unique Application ID (https://developer.android.com/studio/build/application-id.html).
        applicationId = "com.ntechconsulting.revtrack_mobile"
        // You can update the following values to match your application needs.
        // For more information, see: https://flutter.dev/to/review-gradle-config.
        minSdk = flutter.minSdkVersion
        targetSdk = flutter.targetSdkVersion
        versionCode = flutter.versionCode
        versionName = flutter.versionName
    }

    signingConfigs {
        if (signatureDisponible) {
            create("release") {
                storeFile = file(proprietesSignature.getProperty("storeFile"))
                storePassword = proprietesSignature.getProperty("storePassword")
                keyAlias = proprietesSignature.getProperty("keyAlias")
                keyPassword = proprietesSignature.getProperty("keyPassword")
                proprietesSignature.getProperty("storeType")?.let { storeType = it }
            }
        }
    }

    buildTypes {
        release {
            signingConfig = if (signatureDisponible) {
                signingConfigs.getByName("release")
            } else {
                logger.warn("key.properties absent : la version release sera signee avec la cle de debogage, non publiable.")
                signingConfigs.getByName("debug")
            }
        }
    }
}

flutter {
    source = "../.."
}

# RBA Solutions LLC – Developmental Android App

A modern Android application (Jetpack Compose) built for **RBA Solutions LLC**.

## Features (common in professional business apps)

- **Splash / Hero Home** with company logo and clear value proposition
- **Bottom Navigation**: Home · Services · About · Contact
- **Services catalog** – 6 core offerings with feature lists
  - Robotic Process Automation (RPA)
  - Custom Software Development
  - Cloud Solutions & DevOps
  - Business Intelligence & Analytics
  - IT Consulting & Support
  - System Integration
- **About Us** page with company story and values
- **Contact form** with validation + service interest dropdown (demo toast)
- Dark tech theme matching the official logo colors
- Material 3 design system
- Responsive layout suitable for phones

## How to build the APK

### Requirements
- Android Studio Hedgehog (2023.1.1) or newer
- JDK 17+
- Android SDK 34

### Steps

1. Open **Android Studio**
2. **File → Open** and select the `RBASolutionsApp` folder
3. Wait for Gradle sync to finish (it will download dependencies)
4. Connect a device or start an emulator
5. Click **Run** (green triangle) to install the debug APK

### Generate a release / shareable APK

```bash
./gradlew assembleDebug          # → app/build/outputs/apk/debug/app-debug.apk
./gradlew assembleRelease        # (needs signing config)
```

Or in Android Studio: **Build → Build Bundle(s) / APK(s) → Build APK(s)**

The debug APK is ready for internal testing and demos.

## Project structure

```
RBASolutionsApp/
├── app/
│   ├── src/main/
│   │   ├── java/com/rbasolutions/app/
│   │   │   ├── MainActivity.kt
│   │   │   └── ui/
│   │   │       ├── RBASolutionsApp.kt      # Navigation
│   │   │       ├── screens/                # Home, Services, About, Contact
│   │   │       └── theme/
│   │   ├── res/
│   │   │   ├── drawable/logo.png           # Official logo
│   │   │   └── mipmap-hdpi/ic_launcher.png
│   │   └── AndroidManifest.xml
│   └── build.gradle.kts
├── build.gradle.kts
└── settings.gradle.kts
```

## Customization notes

- Replace placeholder contact info (email / phone) in `ContactScreen.kt`
- Add real backend endpoint for the contact form
- Update services text if your actual offerings differ
- Add more screens (Portfolio, Blog, Login) as needed

---
**Version**: 1.0.0-dev  
**Built for**: RBA Solutions LLC  
**Tech stack**: Kotlin · Jetpack Compose · Material 3 · Navigation Compose

# ChatGPT-Control

Android companion app prototype for user-authorized device automation using Android Accessibility Services.

## Overview

This is a **transparent, user-controlled prototype only**. It demonstrates a minimal Android app structure that explains how accessibility permissions work without actually performing any automation.

## Important: Transparency and User Control

This app is designed with privacy and user consent as core principles:

- **No silent service activation**: The app never enables accessibility services automatically
- **No credential collection**: The app does not collect, store, or transmit any credentials
- **No message access**: The app cannot read, access, or intercept messages
- **No background operation**: The app does not run in the background without explicit user action
- **Manual permission only**: Accessibility permission is optional and must be enabled manually by the user in system settings

## What This Prototype Does

- Displays an informational screen explaining the accessibility permission model
- Provides a button that opens the system Accessibility Settings (user must manually enable services)
- Makes it clear that all automation requires explicit user consent and action

## Project Structure

```
ChatGPT-Control/
├── settings.gradle.kts          # Gradle project configuration
├── build.gradle.kts             # Root build configuration
├── app/
│   ├── build.gradle.kts         # App module build config
│   └── src/
│       └── main/
│           ├── AndroidManifest.xml
│           └── java/com/example/chatgptcontrol/
│               └── MainActivity.kt
└── README.md
```

## Build Instructions

### Prerequisites

- Android Studio Hedgehog (2023.1.1) or newer
- JDK 8 or higher
- Android SDK with API level 34

### Building the Project

1. **Clone the repository**:
   ```bash
   git clone https://github.com/Gustavo8881/ChatGPT-Control.git
   cd ChatGPT-Control
   ```

2. **Open in Android Studio**:
   - Launch Android Studio
   - Select "Open" and navigate to the cloned directory
   - Wait for Gradle sync to complete

3. **Build the project**:
   - Select "Build" → "Make Project" or press `Cmd/Ctrl + F9`
   - Or use command line: `./gradlew assembleDebug`

4. **Run the app**:
   - Connect an Android device or start an emulator
   - Click "Run" → "Run 'app'" or press `Shift + F10`

### Manual Testing

Since this is a prototype that does not perform actual automation, you can:

1. Install and launch the app
2. Read the information screen
3. Click "Open Accessibility Settings" to see the system settings
4. Verify that the app does NOT automatically enable any services

## Technology Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose with Material 3
- **Minimum SDK**: 24 (Android 7.0)
- **Target SDK**: 34 (Android 14)
- **Build System**: Gradle with Kotlin DSL

## Important Notes

⚠️ **This is a prototype for educational purposes only.** 

- No APK is published or distributed with this repository
- The code has not been compiled or tested in this repository
- This is a source code template for learning about Android accessibility APIs
- Any real implementation must follow Android's accessibility service guidelines and respect user privacy

## License

This project is provided as-is for educational purposes. Use responsibly and in accordance with Android's accessibility service policies.

## Contributing

This is a minimal prototype. If you want to extend it:

1. Ensure all accessibility features require explicit user consent
2. Never enable services silently
3. Never collect or transmit user data without clear consent
4. Follow Android's accessibility service best practices
5. Document all automation features clearly

## Resources

- [Android Accessibility Services Guide](https://developer.android.com/guide/topics/ui/accessibility/service)
- [Jetpack Compose Documentation](https://developer.android.com/jetpack/compose)
- [Android Developer Guidelines](https://developer.android.org/privacy/security)

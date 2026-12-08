# Common Screens Android Application

## Introduction
Common Screens is an Android application developed using Java and XML in Android Studio. It demonstrates commonly used screens in an Android application with simple navigation and input validation.

## Features
- Splash Screen
- Login Screen
- Registration Screen
- Forgot Password Screen
- Reset Password Screen
- Dashboard
- Profile Screen
- Settings Screen
- Input Validation
- Navigation using Explicit Intents
- Light and Night Color Resources

## Technologies Used
- Android Studio
- Java
- XML
- Android SDK

## Application Screens
1. Splash Screen – Displays the application name.
2. Login Screen – Allows users to enter email and password.
3. Registration Screen – Collects user registration details.
4. Forgot Password – Accepts email for password reset flow.
5. Reset Password – Provides a demo password reset form.
6. Dashboard – Displays Profile, Settings, Notifications and Help.
7. Profile – Allows users to enter profile information.
8. Settings – Displays notification and dark mode switches.

## Navigation Flow
Splash -> Login -> Dashboard -> Profile -> Settings
Login -> Register -> Login
Login -> Forgot Password -> Reset Password -> Login
Profile -> Logout -> Login
 
 ## Project Structure
- `java/` – Contains Java activity files.
- `res/layout/` – Contains XML layout files.
- `res/values/` – Contains strings, colors and themes.
- `res/values-night/` – Contains night-mode resources.
- `AndroidManifest.xml` – Registers application activities.

## How to Run
1. Download or clone this repository.
2. Open the project in Android Studio.
3. Allow Gradle synchronization to complete.
4. Start an Android Emulator.
5. Click the Run button.

## Note
This is an educational project. Login, registration, password reset, profile saving and settings are demonstration features. They do not use a real authentication server or permanent database storage.

## Developed By
MahnoorAnsar – Common Screens Android Application

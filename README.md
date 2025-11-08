# Kaltulator - An Apple-Inspired Calculator App

This is a fully-featured calculator app for Android, inspired by Apple's Calculator app. It's built with modern Android development tools and best practices, including Kotlin, Jetpack Compose, and a clean MVVM architecture.

## Features

*   **Polished UI/UX:** A clean, intuitive interface with light and dark themes, inspired by Apple's Calculator app.
*   **Portrait & Landscape Modes:** A standard calculator in portrait mode and a scientific calculator in landscape mode.
*   **Immediate Execution Mode:** The calculator uses the immediate execution model, just like Apple's Calculator.
*   **Haptic Feedback:** Tactile feedback on button presses for a more engaging user experience.
*   **Swipe-to-Delete:** Swipe across the display to delete the last character.
*   **Scientific Functions:** A full suite of scientific functions in landscape mode, including trigonometric functions, logarithms, and more.
*   **Error Handling:** Proper error handling for invalid operations like division by zero.
*   **Accessibility:** The app is fully accessible with content descriptions for all buttons.
*   **Internationalization:** All strings are localized, making the app easy to translate into other languages.

## Building and Running the App

1.  Clone the repository: `git clone https://github.com/your-username/kaltulator.git`
2.  Open the project in Android Studio.
3.  Build and run the app on an Android device or emulator.

## Design Rationale

### Color Tokens

*   **Light Theme Background:** `#F3F3F3`
*   **Dark Theme Background:** `#0B0B0B`
*   **Digit Button (Light):** `#E0E0E0`
*   **Digit Button (Dark):** `#1E1E1E`
*   **Operator Accent (Light):** `#FF9F0A`
*   **Operator Accent (Dark):** Adapted for contrast

### Spacing

*   **Between Buttons:** 8-12 dp

## Testing

The app includes a comprehensive suite of unit and UI tests to ensure the quality and correctness of the code.

*   **Unit Tests:** The `CalculatorEngine` is fully unit-tested with >90% branch coverage.
*   **UI Tests:** The core user flows are tested with Compose UI tests.

## APK Build Artifact

An APK build artifact can be found in the `app/build/outputs/apk/debug` directory.

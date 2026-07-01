# JavaFX Typing Tutor

A typing tutor application built with Java 17 and JavaFX 21.

## Features
- **3 Modes**: Freestyle, Custom Text, and Java Lessons.
- **On-Screen Keyboard**: Real-time visual feedback.
- **Strict Error Handling**: You must fix typos to proceed.
- **Theme Support**: Toggle between Dark and Light mode.
- **Stats Tracking**: WPM and Accuracy are calculated in real-time and saved to JSON on completion.

## How to Build and Run
1. Ensure Java 17 is installed.
2. Run via Gradle:
   ```bash
   ./gradlew run
   ```
3. Package as a standalone executable:
   ```bash
   ./gradlew jlink
   ./gradlew jpackage
   ```

## File Structure
- `core/`: Pure Java logic (Engine, Stats, Lessons).
- `ui/`: JavaFX components.
- `resources/lessons/`: JSON files containing Java coding snippets.
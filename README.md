# Sinhala Keyboard - Wijesekara

An Android Input Method Editor (IME) app that provides a traditional Sinhala Wijesekara keyboard layout for typing in Sinhala on Android devices.

## Features

- **Traditional Wijesekara Layout**: Authentic Sinhala keyboard layout with proper character mapping
- **Day/Night Themes**: Automatic theme switching based on system settings
- **Modern Design**: Clean Material 3 design with adaptive icon
- **No Dependencies**: Built with only AndroidX core libraries, no third-party dependencies
- **Lightweight**: Minimal app size with fast performance
- **Portrait Support**: Optimized for single-handed portrait typing
- **No Distractions**: No suggestions, autocorrect, haptic feedback, or key sounds - pure typing experience

## Technical Specifications

- **Package**: `com.dilshanzila.keyboard`
- **Min SDK**: 24 (Android 7.0)
- **Target SDK**: 34 (Android 14)
- **Language**: Kotlin
- **Architecture**: AndroidX with Material 3

## Keyboard Layout

The keyboard includes:
- **Numbers Row**: 0-9 digits
- **Four Sinhala Rows**: Traditional Wijesekara character layout
- **Special Keys**: Shift, Space, Enter, Backspace, Switch/Globe key
- **Shift Support**: Single-tap shift for uppercase variants

### Key Features

- Shift toggle behavior (single tap on/off)
- Proper Sinhala Unicode character support
- Language switching via globe key
- Standard punctuation support

## Installation

### Building from Source

1. **Clone the repository**:
   ```bash
   git clone https://github.com/dilshanzila/sinhala-keyboard-wijesekara.git
   cd sinhala-keyboard-wijesekara
   ```

2. **Open in Android Studio**:
   - Open Android Studio
   - Select "Open an existing project"
   - Navigate to the cloned directory

3. **Build and install**:
   ```bash
   ./gradlew assembleDebug
   adb install app/build/outputs/apk/debug/app-debug.apk
   ```

### Enabling the Keyboard

After installation:

1. Go to **Settings** → **System** → **Languages & input** → **Virtual keyboard**
2. Tap **Manage keyboards**
3. Enable **Sinhala Keyboard - Wijesekara**
4. When typing, tap the keyboard icon in the navigation bar and select the Sinhala keyboard

## Development

### Project Structure

```
app/src/main/java/com/dilshanzila/keyboard/
├── KeyboardService.kt      # Main IME service
├── SimpleKeyboardView.kt   # Custom keyboard view
├── KeyboardRenderer.kt     # Key rendering logic
├── Layouts.kt              # Wijesekara layout definition
└── SettingsActivity.kt     # Settings screen
```

### Key Components

- **KeyboardService**: InputMethodService implementation
- **SimpleKeyboardView**: Custom view for keyboard UI and touch handling
- **KeyboardRenderer**: Helper class for drawing keys and themes
- **Layouts**: Static definitions of the Wijesekara keyboard layout

## Contributing

Contributions are welcome! Please feel free to submit issues or pull requests.

## License

This project is open source and available under the [MIT License](LICENSE).

## Acknowledgments

- Traditional Wijesekara keyboard layout used in Sri Lanka
- Material Design 3 guidelines
- Android InputMethodService documentation

---

Built with ❤️ for the Sinhala-speaking community

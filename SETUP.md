# Glyphotchi Project Setup Guide

## Prerequisites

- Android Studio (latest version recommended)
- Nothing Phone 3 or compatible device for testing
- GlyphMatrix SDK (glyph-matrix-sdk-1.0.aar)

## Project Structure

```
glyphotchi/
├── app/
│   ├── src/main/
│   │   ├── java/com/glyphotchi/app/
│   │   │   ├── MainActivity.kt
│   │   │   └── GlyphotchiToyService.kt
│   │   ├── res/
│   │   │   ├── drawable/
│   │   │   ├── layout/
│   │   │   ├── values/
│   │   │   └── xml/
│   │   └── AndroidManifest.xml
│   ├── libs/
│   │   └── README.md
│   └── build.gradle
├── build.gradle
├── settings.gradle
├── gradle.properties
└── README.md
```

## Setup Steps

### 1. Download the GlyphMatrix SDK

1. Visit [GlyphMatrix Developer Kit](https://github.com/Nothing-Developer-Programme/GlyphMatrix-Developer-Kit)
2. Download the `glyph-matrix-sdk-1.0.aar` file
3. Place it in the `app/libs/` directory

### 2. Open in Android Studio

1. Open Android Studio
2. Select "Open an existing Android Studio project"
3. Navigate to the glyphotchi directory and select it
4. Wait for the project to sync and build

### 3. Build and Run

1. Connect your Nothing Phone 3 or compatible device
2. Enable USB debugging on your device
3. Click the "Run" button in Android Studio
4. Select your device and install the app

## How It Works

### MainActivity
- Basic blank activity with just the app title and description
- Ready for you to add your own UI and functionality

### GlyphotchiToyService
- **BLANK BOILERPLATE** - No pre-built patterns or animations
- Properly initializes the GlyphMatrix service connection
- Registers with the device (DEVICE_23112)
- Ready for you to add your own Glyph Matrix patterns
- Handles service lifecycle properly

### Key Features
- **Service Registration**: Properly registered in AndroidManifest.xml
- **Permission Handling**: Includes required `com.nothing.ketchum.permission.ENABLE` permission
- **SDK Integration**: Uses the official GlyphMatrix SDK classes
- **Basic Structure**: Minimal boilerplate ready for your custom implementation
- **Resource Management**: Properly manages GlyphMatrixManager lifecycle

## Getting Started with Your Own Patterns

### 1. Add Your First Pattern
In `GlyphotchiToyService.kt`, add your code after the service connects:

```kotlin
override fun onServiceConnected(componentName: ComponentName) {
    Log.d(TAG, "GlyphMatrix service connected")
    mGM?.register(Glyph.DEVICE_23112)
    
    // Add your Glyph Matrix pattern here
    createYourPattern()
}

private fun createYourPattern() {
    // TODO: Implement your pattern
    // Use GlyphMatrixObject.Builder to create objects
    // Use GlyphMatrixFrame.Builder to create frames
    // Call mGM?.setMatrixFrame(frame.render()) to display
}
```

### 2. Basic Pattern Structure
```kotlin
// Create an object
val object = GlyphMatrixObject.Builder()
    .setImageSource(yourBitmap)
    .setScale(100)
    .setPosition(0, 0)
    .build()

// Create a frame
val frame = GlyphMatrixFrame.Builder()
    .addTop(object)
    .build(applicationContext)

// Display it
mGM?.setMatrixFrame(frame.render())
```

## Customization

### Adding New Patterns
1. Modify the `onServiceConnected` method in `GlyphotchiToyService.kt`
2. Create your bitmap patterns or use text
3. Use `GlyphMatrixObject.Builder` to configure your objects
4. Build frames with `GlyphMatrixFrame.Builder`

### Changing the Preview Image
1. Replace `app/src/main/res/drawable/img_toy_preview.xml` with your own image
2. Ensure it's a 1:1 aspect ratio for best results
3. Update the manifest if you change the resource name

### Modifying the UI
1. Edit `app/src/main/res/layout/activity_main.xml`
2. Update strings in `app/src/main/res/values/strings.xml`
3. Modify `MainActivity.kt` for new functionality

## Testing

### On Device
- Install the app on a Nothing Phone 3
- Go to Settings > Glyph Interface > Glyph Toys
- Find "Glyphotchi" in the list
- Enable it to see your patterns on the Glyph Matrix

### Debugging
- Check logcat for "GlyphotchiToyService" tags
- Monitor service lifecycle events
- Verify permissions are granted

## Troubleshooting

### Build Issues
- Ensure the SDK AAR file is in the correct location
- Check that all dependencies are resolved
- Verify Android SDK versions match

### Runtime Issues
- Check device compatibility
- Verify permissions are granted
- Monitor logcat for error messages

## Next Steps

1. **Create Your First Pattern**: Start with a simple static image or text
2. **Add Animations**: Implement frame-by-frame animations
3. **User Interaction**: Add touch or button controls
4. **Custom Patterns**: Create more complex visual designs
5. **Settings**: Add user-configurable options

## Resources

- [GlyphMatrix Developer Kit](https://github.com/Nothing-Developer-Programme/GlyphMatrix-Developer-Kit)
- [GlyphMatrix Example Project](https://github.com/Nothing-Developer-Programme/GlyphMatrix-Example-Project)
- [Nothing Developer Programme](https://developer.nothing.com/)

## Support

For issues related to the GlyphMatrix SDK, contact: GDKsupport@nothing.tech

For project-specific issues, check the project repository or create an issue.

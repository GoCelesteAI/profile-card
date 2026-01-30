# Profile Card — Compose Desktop

A profile card UI built with Kotlin and Compose Multiplatform. Demonstrates layouts, styling, and Material 3 components for desktop applications.

![Kotlin](https://img.shields.io/badge/Kotlin-2.1-7F52FF?logo=kotlin&logoColor=white)
![Compose](https://img.shields.io/badge/Compose_Multiplatform-1.7.3-4285F4?logo=jetbrains&logoColor=white)
![Material3](https://img.shields.io/badge/Material_3-dark_theme-6650A4)

## What You'll Learn

- **Layout composables** — `Column`, `Row`, and `Box` for vertical, horizontal, and layered layouts
- **Modifier chains** — `.size()`, `.clip()`, `.background()`, `.padding()`, `.fillMaxWidth()`
- **Shape clipping** — `CircleShape` for avatars, `RoundedCornerShape` for cards and buttons
- **Text styling** — `fontSize`, `fontWeight`, `lineHeight`, `textAlign`
- **Material 3 components** — `Card`, `Button`, `Divider`, `Surface`, `darkColorScheme()`
- **Reusable composables** — Extracting `StatItem` with parameters

## Prerequisites

- **JDK 17+** — `java -version`
- **Gradle 8.10+** — or use the Gradle wrapper (`./gradlew`)

## Run the App

```bash
# Clone the repo
git clone https://github.com/GoCelesteAI/profile-card.git
cd profile-card

# Generate the Gradle wrapper (if not present)
gradle wrapper

# Run the app
./gradlew run
```

The app window opens with a dark-themed profile card centered on screen.

## Project Structure

```
profile-card/
├── build.gradle.kts          # Kotlin JVM + Compose plugins, Material 3 dependency
├── settings.gradle.kts       # Plugin repositories
├── gradle.properties         # JVM memory settings
└── src/main/kotlin/
    ├── Colors.kt             # Color palette (purple accents, dark backgrounds)
    ├── StatItem.kt           # Reusable stat composable (value + label)
    ├── ProfileCard.kt        # Main card layout with avatar, stats, bio, button
    └── Main.kt               # App entry point, dark theme, window setup
```

## Key Concepts

### Layouts

```kotlin
Column { ... }  // Stacks children vertically
Row { ... }     // Stacks children horizontally
Box { ... }     // Layers children on top of each other
```

### Modifier Chains

```kotlin
Modifier
  .size(96.dp)
  .clip(CircleShape)
  .background(Purple40)
```

### Reusable Composables

```kotlin
@Composable
fun StatItem(value: String, label: String) {
  Column(horizontalAlignment = Alignment.CenterHorizontally) {
    Text(value, fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Purple80)
    Text(label, fontSize = 13.sp, color = PurpleGrey80)
  }
}
```

## Tech Stack

| Component | Version |
|-----------|---------|
| Kotlin | 2.1.0 |
| Compose Multiplatform | 1.7.3 |
| Material 3 | via `compose.material3` |
| Gradle | 8.10 |
| JDK | 17+ |

## Part of Kotlin Desktop Series

This project accompanies **Lesson 02: Layouts & Styling** from the [Kotlin Desktop tutorial series](https://www.youtube.com/@CelesteAI).

| Lesson | Topic |
|--------|-------|
| 01 | Getting Started — Hello World with Compose Desktop |
| **02** | **Layouts & Styling — Profile Card (this repo)** |
| 03 | State & User Input (coming soon) |

## License

MIT

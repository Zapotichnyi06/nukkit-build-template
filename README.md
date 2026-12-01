# Nukkit Build Template

A template for large-scale Nukkit plugins with a structured architecture for commands, listeners, managers, modules, tasks, and utilities.

## Getting Started

1. Rename the project folder.
2. Replace all `__BUILD_NAME__` placeholders with your plugin name in `PascalCase`.
3. Replace `__build_name__` with your lowercase package name.
4. Update the `group` in `build.gradle` and the metadata in `plugin.yml` if needed.
5. Add your Telegram username to `AUTHOR.md`.

To find all placeholders, run:

```bash
rg '__[A-Z_]+__|__build_name__'
```

## Build

Requires JDK 21.

```bash
./gradlew build
```

The compiled JAR file will be available in `build/libs/`.

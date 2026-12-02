# Nukkit Build Template

[![Build](https://github.com/Zapotichnyi06/nukkit-build-template/actions/workflows/build.yml/badge.svg)](https://github.com/Zapotichnyi06/nukkit-build-template/actions/workflows/build.yml)

A structured Java starter for a Nukkit-MOT plugin with several features. It includes package folders for commands, listeners, managers, modules, tasks, and utilities.

This starter produces a plugin JAR for an existing Nukkit-MOT server.

## Choose a starter

Use this starter when a plugin is expected to contain multiple related features. For a smaller starting point, see [nukkit-plugin-template](https://github.com/Zapotichnyi06/nukkit-plugin-template).

## Requirements

- **JDK 21**. The build requests a Java 21 toolchain.
- The included **Gradle 8.10 wrapper**; a separate Gradle installation is unnecessary.
- Network access to Gradle distribution services, the Gradle Plugin Portal, Maven Central, and the configured Nukkit-MOT Maven repository on the first build.
- A Nukkit-MOT server compatible with the API used by your plugin.

The compile-time API dependency is `cn.nukkit:Nukkit:MOT-SNAPSHOT` from the repository configured in `build.gradle`. It is `compileOnly`: the server supplies the API at runtime. Compatibility with other Nukkit forks or a particular Bedrock version must be checked against the server you deploy to.

## Create your plugin

1. Click **Use this template → Create a new repository**, then clone your new repository. To explore the starter without creating a repository, clone this one directly:

   ```sh
   git clone https://github.com/Zapotichnyi06/nukkit-build-template.git
   cd nukkit-build-template
   ```

2. Choose a plugin name and a lowercase Java package segment. For example:

   | Placeholder | Example | Where to replace it |
   | --- | --- | --- |
   | `__BUILD_NAME__` | `ServerCore` | `build.gradle`, `src/main/resources/plugin.yml`, and Java log messages |
   | `__build_name__` | `servercore` | The Gradle group, Java package/import declarations, and the `main` entry in `plugin.yml` |

3. Rename the package directory as well as replacing text in files:

   ```sh
   mv src/main/java/com/zapotichnyi06/__build_name__ \
      src/main/java/com/zapotichnyi06/servercore
   ```

   If you change the base package `com.zapotichnyi06`, update its directory path, Java declarations/imports, Gradle group, and `plugin.yml` together.

4. Set `rootProject.name` in `settings.gradle`. Review the plugin name, author, description, API version, and version in `src/main/resources/plugin.yml`; keep the descriptor version aligned with `version` in `build.gradle`.
5. Replace the author/contact details in `AUTHOR.md` and the descriptor with your own. Update the README badge and repository links to point to your new repository.
6. Check for remaining source placeholders. If you have ripgrep installed:

   ```sh
   rg '__BUILD_NAME__|__build_name__' build.gradle settings.gradle src
   ```

   After personalization, this search should produce no matches. The README intentionally documents the original placeholder names.

## Build

On macOS or Linux:

```sh
./gradlew --no-daemon build
```

On Windows PowerShell:

```powershell
.\gradlew.bat --no-daemon build
```

The `build` task also runs `shadowJar`. Find the plugin JAR in `build/libs/`:

```text
build/libs/ServerCore-0.1.0-SNAPSHOT.jar
```

This example assumes the plugin name and version above. Before personalization, the Shadow JAR uses the `__BUILD_NAME__` name. Gradle also produces its regular Java JAR, which uses `rootProject.name`; select the plugin-named Shadow JAR when installing.

## Install on your server

1. Build your personalized plugin.
2. Copy the plugin JAR into the `plugins/` directory of your Nukkit-MOT server.
3. Start or restart the server, then check its log for the plugin's enable message.
4. Exercise your added behavior on a test server before deploying it to your players.

## Project layout

```text
src/main/java/com/zapotichnyi06/__build_name__/
    Main.java               Plugin entry point
    commands/               Command handlers
    listeners/              Event listeners; ExampleListener is registered by Main
    managers/               Feature/service coordination
    modules/                Groups of related features
    tasks/                  Scheduled work
    utils/                  Shared helpers
src/main/resources/
    plugin.yml              Plugin metadata and main-class path
build.gradle                Java toolchain, dependencies, and Shadow JAR
settings.gradle             Gradle project name
AUTHOR.md                   Author/contact details
```

Only `Main` and `ExampleListener` contain starter code. The other package folders are empty extension points; the template does not supply a module loader or service framework. `Main.getInstance()` exposes the plugin instance set during enable.

## Organize a growing plugin

The package folders are conventions, not an automatic registration system:

| Folder | Suggested responsibility |
| --- | --- |
| `commands/` | Parse player or console input and delegate the requested work. |
| `listeners/` | React to server events and forward them to the relevant feature. |
| `managers/` | Own shared feature state and coordinate operations. |
| `modules/` | Group related parts of a larger feature when that separation is useful. |
| `tasks/` | Hold scheduled work with a clear owner and cancellation path. |
| `utils/` | Keep small reusable helpers that do not own a feature's lifecycle. |

Start a feature with only the classes it needs. Construct shared dependencies in `Main.onEnable()` and pass them to the commands, listeners, or tasks that use them. Register new listeners explicitly, following the existing `ExampleListener` registration. Declare and connect commands according to the command API you choose; placing a class in `commands/` does not expose a server command.

When adding repeating tasks, files, connections, or other resources, define who owns them and release them during plugin shutdown. Keep that cleanup in `onDisable()` or an explicit shutdown method called from it. Avoid adding a separate module loader until the project actually needs one.

The starter provides folder structure and one listener, so these are extension guidelines rather than features already implemented by the template.

## Continuous integration

[GitHub Actions](https://github.com/Zapotichnyi06/nukkit-build-template/actions/workflows/build.yml) builds the plugin on Java 21 for pushes to `main`, pull requests, and manual runs. The workflow uses the checked-in Gradle wrapper and publishes the resulting `build/libs/*.jar` files as a **plugin-jars** artifact retained for seven days.

The workflow requires no repository secrets. It checks compilation and packaging; it does not start a Nukkit-MOT server. The starter currently contains no automated gameplay tests. Dependency repositories must be available, and `MOT-SNAPSHOT` can change upstream.

Plugin resolution uses Maven Central directly and the Gradle Plugin Portal, as declared in `settings.gradle`. This also makes standard transitive plugin dependencies available without relying solely on the portal's Maven Central redirects.

## Troubleshooting

| Problem | Check |
| --- | --- |
| Java 21 toolchain is missing | Install JDK 21 and point `JAVA_HOME` to it. Run `./gradlew --version` to inspect the JVM used by Gradle. |
| The Nukkit dependency cannot be resolved | Check connectivity to the Maven repository in `build.gradle` and whether `MOT-SNAPSHOT` is available. |
| The server cannot load the plugin's main class | Ensure the Java package, package directory, and `main` entry in `plugin.yml` match. |
| `gradlew` is not executable after copying files | On macOS/Linux, run `chmod +x gradlew`, then build again. |

## Author and licensing

Created by [Zapotichnyi06](https://github.com/Zapotichnyi06). See [AUTHOR.md](AUTHOR.md) for contact information.

No open-source license has been selected for this starter. Review reuse terms before distributing a derivative project.

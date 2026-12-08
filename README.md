# Beerings

Beerings is a privacy-first Android and iOS app in development. Its compass will point toward the nearest confirmed-open pub, and its visited collection will stay on the device. Distances will be straight-line geographical distances.

## Project structure

| Path | Responsibility |
| --- | --- |
| `androidApp` | Android application, process startup, lifecycle and native integrations |
| `iosApp` | Native SwiftUI application and Xcode integration |
| `sharedLogic` | Kotlin Multiplatform logic for Android, iOS device and Apple Silicon simulator |
| `sharedUI` | Android-facing Compose and Material 3 UI |
| `gradle/libs.versions.toml` | Gradle dependency and plugin versions |
| `docs` | Architecture, development, data-provider, testing and decision records |

## Status

Phase 1 configures the shared toolchain, application dependency injection, HTTP infrastructure and Room tooling, while retaining the wizard screens. See [development](docs/development.md) to build locally and [testing](docs/testing.md) for verification commands.

The next increment adds shared pub models, geometry, discovery contracts, a fake provider and Room visit persistence. Later phases add the Compass and Visited screens with Control state, foreground location and heading, live discovery, and release verification.

See [AGENTS.md](AGENTS.md) for repository conventions.

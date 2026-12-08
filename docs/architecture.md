# Architecture

The native UIs call shared presentation logic. Presentation depends on domain contracts and use cases. Data repositories and platform services implement those contracts. Koin assembles the graph at process startup and stays out of business logic.

| Package under `com.sethlen.beerings` | Responsibility |
| --- | --- |
| `domain` | Models, repository and service contracts, and use cases that own business rules |
| `data` | Repositories, network DTOs and provider adapters, Room and mapping |
| `presentation` | Feature state, actions, effects, controllers and lifecycle ViewModels |
| `di` | Shared modules and platform startup bindings |
| `core` | Shared primitives when several features need them |

Phase 1 adds `di` and `data.remote`. Create other packages as their first implementations arrive. The shared source sets are `commonMain`, `androidMain`, and `iosMain`, with tests in `commonTest`, `androidHostTest`, and `iosTest`.

## Presentation and lifecycle

A Control action starts a mutator that calls injected use cases and emits private mutations. A deterministic reducer applies each mutation to immutable state. Use an EffectController for navigation and other transient events. Keep a single source of screen state. Give long-lived location and effects collectors an explicit lifecycle, coordinate refresh cancellation, and keep heading changes out of discovery.

Android routes collect state with `collectAsStateWithLifecycle` and pass state and callbacks to previewable Compose screens. SwiftUI owns its native ViewModel lifecycle and collects Kotlin state through a thin, cancellable observation adapter when feature flows are introduced. See [the interop decision](decisions/0001-native-ui.md).

## Infrastructure

Each platform starts Koin once through `BeeringsBootstrap`. The app graph supplies an application-scoped HTTP client, built lazily with OkHttp on Android and Darwin on iOS. Swift only calls the explicit bootstrap entry point. Add database, repository, use-case and presentation bindings when concrete implementations are introduced. Resolve them at composition boundaries, and use constructor injection throughout.

Room 3 and KSP are configured for Android, iOS arm64 and iOS Simulator arm64. Export schema JSON under `sharedLogic/schemas` starting with the first database version. Use the bundled SQLite driver and platform database paths. Visit rows carry their own pub snapshots, enforce provider-qualified uniqueness, and survive discovery cache eviction. Future schema changes require a tested migration path. Exclude the database from cloud backup and device transfer, and expose explicit visit deletion before shipping persistence.

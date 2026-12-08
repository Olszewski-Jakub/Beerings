# Beerings engineering instructions

- Work in the existing Gradle modules and keep the app IDs and `SharedLogic` framework name stable. Phase 1 retains the wizard screens. See [the README](README.md) for phase status.
- Put business rules and contracts in `sharedLogic` common Kotlin. Keep domain code independent of frameworks. Presentation calls domain use cases. Data and platform adapters implement domain contracts. Inject constructors and keep Koin resolution at application entry points.
- Use Control's published APIs for feature state. ViewModels own controller scopes, reducers are pure, and mutations stay private. Use an EffectController for transient effects. Preserve coroutine cancellation and keep discovery out of the heading update path.
- Keep Android's entry point, lifecycle and permissions in `androidApp` and Compose screens in `sharedUI`. Keep iOS screens, navigation and permissions native in `iosApp`. Collect screen state with each platform's lifecycle and keep platform adapters thin.
- Put Gradle dependency and plugin versions in `gradle/libs.versions.toml`. Verify changes against the existing Kotlin, AGP, Gradle and Xcode toolchain. Follow Kotlin official style and use ktlint and Detekt.
- Ask for foreground location only when the feature needs it. Keep visits on-device and out of backups. Avoid location and visit data in logs. Use fake discovery during development and testing, and document coordinate disclosure before live discovery ships.
- Prefer deterministic `commonTest` coverage with fake services, clocks and Ktor MockEngine. Use platform tests for Room and native integration. Keep schema JSON and test migrations before changing user data.
- Run `./gradlew :androidApp:assembleDebug :sharedLogic:testAndroidHostTest :sharedUI:testAndroidHostTest`, `./gradlew :sharedLogic:iosSimulatorArm64Test`, and `./gradlew ktlintCheck detekt`. For Swift integration, run the Xcode build in [development](docs/development.md). Report commands that failed or could not run.
- A change is done when the relevant build and tests pass, current behaviour is preserved outside the intended change, privacy rules still hold, and any material design decision or local setup change is documented.

Read [architecture](docs/architecture.md), [testing](docs/testing.md), and the [upstream Control skill](https://github.com/floschu/control/blob/develop/skills/floschu-control/SKILL.md) when working on shared features.

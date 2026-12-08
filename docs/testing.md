# Testing

Run the Android host tests, iOS Simulator tests and Kotlin checks from the repository root.

```sh
./gradlew :sharedLogic:testAndroidHostTest :sharedUI:testAndroidHostTest
./gradlew :sharedLogic:iosSimulatorArm64Test
./gradlew ktlintCheck detekt
```

Put portable tests under `sharedLogic/src/commonTest`. Prefer Kotlin Test, virtual time from Coroutines Test, Turbine for Flow assertions, and Ktor MockEngine. Use fake service implementations and explicit clocks. Test Control through its real controller API, injecting a test dispatcher and scope, and assert states and effects observable by the UI. Keep hardware, live endpoints and wall-clock delays out of shared tests.

Use `androidHostTest` or platform integration targets for Android-specific behaviour and `iosTest` for Kotlin/Native behaviour. Exercise Room queries, uniqueness and migration paths against real bundled SQLite. Check in Room-generated schema JSON when the first database is added and update migration tests with schema changes. Cover native UI and lifecycle on both platforms as the screens arrive.

Phase 1 retains the wizard tests and adds shared tests for Control dispatch and reduction plus HTTP JSON decoding, retry limits, write handling, and HTTPS enforcement. The tests use no external services.

## Phase 1 verification

The Android debug app, seven Android host tests, six Kotlin/Native simulator tests, ktlint and Detekt passed on Apple Silicon. Xcode 27.2 built the native iOS app for the simulator in Debug and the unsigned device target in Release.

A temporary Room database in a scratch copy generated a DAO for each configured platform and exported its first schema. Beerings gets its own database, schema history and persistence tests in Phase 2. Physical device behaviour and signed installation are part of later verification.

# Development

Use an Apple Silicon Mac for the full build matrix. The wizard pins the Gradle daemon to Azul JDK 21. Point the wrapper launcher at a suitable local JDK and use the Android SDK 37.1 platform with that installation configured in Android Studio or local Gradle settings. Xcode must have the iOS SDK and an installed simulator runtime. The wizard's Android bytecode target is JVM 11.

```sh
export JAVA_HOME="$(/usr/libexec/java_home -v 21)"
./gradlew :androidApp:assembleDebug
./gradlew :sharedLogic:compileKotlinIosArm64
xcodebuild -project iosApp/iosApp.xcodeproj -scheme iosApp -configuration Debug \
  -destination 'generic/platform=iOS Simulator' -derivedDataPath build/xcode \
  CODE_SIGNING_ALLOWED=NO build
```

Run `androidApp` from Android Studio for device or emulator work. Open `iosApp/iosApp.xcodeproj` for SwiftUI work. The native app's build phase invokes `:sharedLogic:embedAndSignAppleFrameworkForXcode`. For an unsigned device build, use `-configuration Release -destination 'generic/platform=iOS'` with the same Xcode command. Physical device installation requires a local signing team.

## Dependency decisions

`gradle/libs.versions.toml` is the source of truth. Keep the wizard's Kotlin, AGP, Compose, Material 3, Gradle and platform targets. Use the existing AndroidX Lifecycle version for shared ViewModels and Android collection. Control 2.1.0 provides Android JVM and Kotlin/Native variants. Koin starts in each native app, and the Ktor engines are target-specific. The serialization compiler plugin follows the project's Kotlin version.

Room 3 and bundled SQLite are paired with KSP2 for each shared target. Detekt 2.0.0-alpha.7 is the prerelease selected for the Gradle 9.9.3 line. Detekt analyses authored Kotlin sources and ktlint checks those sources and the Gradle scripts. Generated Compose and KSP outputs are outside the lint scope. See [Detekt's compatibility table](https://detekt.dev/docs/introduction/compatibility/) and [Room's KMP setup](https://developer.android.com/kotlin/multiplatform/room).

The upstream Control skill is available in this developer environment through the configured skills links. To register it on another machine, install the `skills/floschu-control` directory from the upstream `develop` branch using the local agent's installer. [Official Control skill](https://github.com/floschu/control/blob/develop/skills/floschu-control/SKILL.md)

## HTTP client

The client decodes JSON, rejects non-HTTPS requests and non-success responses, and leaves redirects to the caller. GET responses with status 502, 503 or 504 get at most two retry attempts with backoff. Connection, request, and socket timeouts are 5, 15, and 10 seconds where supported by the platform engine. Debug diagnostics emit the numeric response status. Provider-specific error mapping and request throttling belong with the discovery integration.

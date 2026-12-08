# 0001 Keep native presentation and the wizard toolchain

Status — accepted for Phase 1.

The wizard already uses Compose on Android and SwiftUI on iOS. Keep `sharedUI` Android-facing and link only the static `SharedLogic` framework into iOS. The Android app explicitly depends on both modules, and `sharedUI` uses shared logic without re-exporting it.

Retain Kotlin 2.5.0, Gradle 9.9.3, AGP 9.3.1, the wizard Compose and Material 3 versions, Android API 32 minimum, and iOS 18.2 minimum. Retain the native Swift framework build phase and use availability checks for Liquid Glass when implementing the iOS feature screens.

Control remains the shared state engine. SKIE currently documents compatibility through Kotlin 2.4.10. Phase 1's bootstrap needs only ordinary Kotlin/Native Swift interoperability. Evaluate SKIE when native flow collection first needs a bridge, using a supported version or a small lifecycle-bound adapter. [SKIE compatibility](https://skie.touchlab.co/intro)

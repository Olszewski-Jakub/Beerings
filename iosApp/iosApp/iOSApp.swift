import SwiftUI
import SharedLogic

@main
struct iOSApp: App {
    private static let bootstrap: Void = {
        #if DEBUG
        BeeringsBootstrap.shared.initialize(debug: true)
        #else
        BeeringsBootstrap.shared.initialize(debug: false)
        #endif
    }()

    init() {
        _ = Self.bootstrap
    }

    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}

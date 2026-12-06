import SwiftUI
import SearchShared

struct SearchView: UIViewControllerRepresentable {
    func makeUIViewController(context: Context) -> UIViewController {
        SearchControllerKt.searchController()
    }
    func updateUIViewController(_ controller: UIViewController, context: Context) {}
}

@main
struct SearchRepoApp: App {
    var body: some Scene {
        WindowGroup { SearchView().ignoresSafeArea(.keyboard) }
    }
}

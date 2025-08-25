import SwiftUI
import MultiPlatformLibrary

struct ContentView: View {
    let viewModel: AppViewModel = KoinHelper().getAppViewModel()
    var body: some View {
        TabView {
            GridViewAnime(viewModel: viewModel).tabItem {
                Image(systemName: "house")
                Text("Home")
            }
        }
    }
}

struct ContentView_Previews: PreviewProvider {
    static var previews: some View {
        ContentView()
    }
}

import SwiftUI
import MultiPlatformLibrary
import SDWebImageSwiftUI

struct GridViewAnime: View {
    let viewModel: AppViewModel
    @State private var uiState: AnyObject? = nil
    @State private var items: [MultiPlatformLibrary.Anime] = []

    private let adaptaiveColumns = [GridItem(.adaptive(minimum: 170))]

    var body: some View {
        let appUiState = viewModel.animateState
            NavigationView{
                VStack{
                    switch(uiState){
                    case is AnimateListState.Loading:
                        LoadingView()
                    case let successState as AnimateListState.Success:
                        ScrollView{
                            LazyVGrid(columns: adaptaiveColumns, spacing: 20){
                                ForEach(successState.data,id: \.self){ anime in
                                    AnimeGridItem(onClick: {}, anime:anime)
                                }
                            }
                        }
                    case is AnimateListState.Error:
                        ErrorView()
                    default:
                        ErrorView()
                    }
                }
                .padding([.horizontal])
                .navigationTitle("Animax")
            }.task {
                appUiState.subscribe { state in
                    self.uiState = state!
                }
            }
        }
}

struct AnimeGridItem: View {
    let onClick: () -> Void
    let anime: MultiPlatformLibrary.Anime

    var body: some View {
        VStack(alignment: .leading, spacing: 8) {
            if let urlString = (anime.images.jpg.imageUrl) as String?,
               let url = URL(string: urlString) {
                WebImage(url: url)
                    .resizable()
                    .indicator(.activity)
                    .scaledToFill()
                    .frame(height: 180)
                    .clipped()
                    .cornerRadius(10)
            }
            Text(anime.titleEnglish ?? anime.title ?? "")
                .font(.headline)
                .lineLimit(2)
        }
        .contentShape(Rectangle())
        .onTapGesture { onClick() }
    }
}

struct LoadingView: View {
    var body: some View {
        ProgressView()
            .padding()
    }
}

struct ErrorView: View {
    var body: some View {
        Text("An error occurred. Please try again.")
            .foregroundColor(.red)
            .padding()
    }
}

struct GridViewAnime_Previews: PreviewProvider {
	static var previews: some View {
		GridViewAnime(viewModel: KoinHelper().getAppViewModel())
	}
}

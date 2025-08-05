package commands;

import java.util.List;

import dto.Manga;
import service.MangaService;

public class SearchCommand implements Command {

	@Override
	public void execute(List<String> args) {
		System.out.println("Buscando mangas...");		

		StringBuilder searchTermBuilder = new StringBuilder();
		String provider = "mangadex";

		for (int i = 0; i < args.size(); i++) {

			String currentArg = args.get(i);

			if (currentArg.equals("-p")) {
				if (i + 1 < args.size()) {
					provider = args.get(i + 1);
					i++;
				} else {
					System.err.println("Error: La opción " + currentArg + " requiere un valor.");
                    return;
				}
			} else {
				searchTermBuilder.append(currentArg).append(" ");
			}
		}
		
		String searchTerm = searchTermBuilder.toString().trim();
		if (searchTerm.isEmpty()) {
            System.err.println("Error: Debes proporcionar un término de búsqueda.");
            return;
		}

		
		MangaService mangaService = new MangaService();
		
		List<Manga> mangas = mangaService.searchManga(searchTerm, provider);
	
		for (Manga manga : mangas) {
			System.out.println("Id: " + manga.getId());
			System.out.println("Título: " + manga.getTitle());
			System.out.println("----------------------------");
		}
	}
}
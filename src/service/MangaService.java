package service;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.List;

import com.google.gson.Gson;

import dto.Manga;
import dto.MangaSearchResponse;

public class MangaService {
	
	private final String BASE_URL = "https://manganiapi.vercel.app/manga/";
	
	private final String PROVEEDORES[] = {"mangadex/","mangahere/"};
	private final String INFO_MANGA_URL_MANGAHERE = "info?id=";
	private final String INFO_MANGA_URL_MANGADEX = "info/";
	private final String GET_MANGA_CHAPTER_URL_MANGAHERE = "read?chapterId=";
	private final String GET_MANGA_CHAPTER_URL_MANGADEX = "read/";
	
	
	public List<Manga> searchManga(String nameManga, String proveedor) {
		
		HttpClient client = HttpClient.newHttpClient();
		
		
        String encodedMangaName = URLEncoder.encode(nameManga, StandardCharsets.UTF_8);

		
		HttpRequest request = HttpRequest.newBuilder()
				.uri(URI.create(BASE_URL + PROVEEDORES[0] + encodedMangaName)).GET().build();
		
		
		List<Manga> mangas = null;
		
		try {
            // 3. Enviar la petición de forma síncrona (bloqueante)
            // El BodyHandlers.ofString() le dice al cliente que queremos el cuerpo como un String.
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            
            Gson gson = new Gson();
            
            MangaSearchResponse searchResponse = gson.fromJson(response.body(), MangaSearchResponse.class);
            
            if (searchResponse != null && searchResponse.getResults() != null) {
            	mangas = searchResponse.getResults();
            }

        } catch (IOException | InterruptedException e) {
            System.err.println("Error al realizar la petición: " + e.getMessage());
            // Es buena práctica manejar la InterruptedException
            Thread.currentThread().interrupt();
        }
		
		
		return mangas;
	}
	
	
	
	
	
	
	
	
	
	
	
	

}

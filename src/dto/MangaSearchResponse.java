package dto; 

import java.util.List;


public class MangaSearchResponse {

    private List<Manga> results;

    public List<Manga> getResults() {
        return results;
    }

    public void setResults(List<Manga> results) {
        this.results = results;
    }
}
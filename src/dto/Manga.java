package dto;

public class Manga {
	
	private String id;
	private String title;
	private String description;
	
	private Chapter[] chapters;
	
	
	public Manga(String id, String title, String description) {
		this.id = id;
		this.title = title;
		this.description = description;
	}
	
	public Chapter[] getChapters() {
		return chapters;
	}

	public void setChapters(Chapter[] chapters) {
		this.chapters = chapters;
	}


	public String getId() {
		return id;
	}


	public void setId(String id) {
		this.id = id;
	}


	public String getTitle() {
		return title;
	}


	public void setTitle(String title) {
		this.title = title;
	}


	public String getDescription() {
		return description;
	}


	public void setDescription(String description) {
		this.description = description;
	}
}

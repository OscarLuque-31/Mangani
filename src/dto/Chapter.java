package dto;

public class Chapter {
	
	private Page[] pages;
	
	public Chapter(Page[] pages) {
		this.setPages(pages);
	}

	public Page[] getPages() {
		return pages;
	}

	public void setPages(Page[] pages) {
		this.pages = pages;
	}
}

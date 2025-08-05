package dto;

public class Page {
	
	private String urlImg;
	private int pageNumber;
	private String Referer;
	
	
	public Page(String urlImg, int pageNumber, String Referer) {
		this.setPageNumber(pageNumber);
		this.setReferer(Referer);
		this.setUrlImg(urlImg);
	}
	
	public Page(String urlImg, int pageNumber) {
		this.setUrlImg(urlImg);
		this.setPageNumber(pageNumber);
	}


	public String getUrlImg() {
		return urlImg;
	}


	public void setUrlImg(String urlImg) {
		this.urlImg = urlImg;
	}


	public int getPageNumber() {
		return pageNumber;
	}


	public void setPageNumber(int pageNumber) {
		this.pageNumber = pageNumber;
	}


	public String getReferer() {
		return Referer;
	}


	public void setReferer(String referer) {
		Referer = referer;
	}
	

}

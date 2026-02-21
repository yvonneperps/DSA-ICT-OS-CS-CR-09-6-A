package MatrixMultiplication.java;


	public class BrowserApp {

	    public static void main(String[] args) {

	        Browser browser = new Browser();

	        browser.visit("google.com");
	        browser.visit("youtube.com");
	        browser.visit("github.com");

	        browser.back();
	        browser.back();
	        browser.forward();
	    }
	}




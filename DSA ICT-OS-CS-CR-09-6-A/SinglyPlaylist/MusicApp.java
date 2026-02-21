package MatrixMultiplication.java;

public class MusicApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Playlist playlist = new Playlist();
		playlist.addsong(new Song("Menu", "Bayanni", 5));
		playlist.addsong(new Song("Halo", "Beyonce", 4));
		playlist.addsong(new Song("let her go", "Chris Martin", 6));
		playlist.playall();
		

	}

}

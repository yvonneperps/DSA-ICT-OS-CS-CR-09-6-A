package MatrixMultiplication.java;

class Playlist {
SongNode head;
Playlist(){
	this.head = null;
}
void addsong(Song song) {
	SongNode newNode = new SongNode(song);
	if(head == null) {
		head = newNode;
		return;
	}
	SongNode temp = head;
	while(temp.next !=null) {
		temp = temp.next;
		}
	temp.next = newNode;
}
void playall() {
	SongNode current = head;
	while(current !=null) {
		playsong(current.song);
		current = current.next;
	}
	System.out.println("End of playlist");
}
void playsong(Song song) {
	System.out.println("Playing: " + song.title + "artist: " + song.artist + "duration: " + song.duration + " s ");
	try {
		Thread.sleep(song.duration * 1000l);
	}catch(InterruptedException e) {
		System.out.println("play interrupted");
	}
}
}

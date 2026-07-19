import java.io.*;
public class Mian {

	public static void main(String[] args) throws FileNotFoundException {
		WordList a = new WordList("WordList.txt", 1, 6);
		Board m = new Board(a, 5);
		System.out.println(m.toString());
		
	}

}
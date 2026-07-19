import java.util.*;
import java.io.*;
public class IDiedFromAPieEatingContest {

	public static void main(String[] args) throws FileNotFoundException{
		WordList wordlist = new WordList("WordList.txt", 1, 28);
		Board a = new Board(wordlist, 5);
		System.out.println(a.toString());
	}
}
	
	
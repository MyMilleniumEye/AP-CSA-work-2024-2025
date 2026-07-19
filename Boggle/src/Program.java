/* Sameer Taticherla's Chp 12. PP 4/14/2025
This program's function is to create all of the classes and display the words found by the Boggle program. */
import java.util.*;
import java.io.*;
public class Program {

	public static void main(String[] args) throws FileNotFoundException{
		// This is the main method, where all of the other classes' code is stitched together.
		System.out.println("Welcome to Boggle, by Sameer Taticherla");
		WordList words = new WordList("WordList.txt", 3, 8);
		Board bored = new Board(words, 4);
		System.out.println(bored.toString());
		ArrayList<String> list= bored.find();
		Collections.sort(list, new WordComparator());
		System.out.println("Found "+list.size()+" word(s)");
		int c = 0;
		for (String word : list) {
			if (word.length()!= c){
				c = word.length();
				System.out.println("\n"+c+" letter words");
			}
			System.out.println(word);
		}
	}

}

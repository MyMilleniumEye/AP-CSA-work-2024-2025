/* Sameer Taticherla's Chp 12. PP 4/14/2025
This program's function is to create the boggle board, and find all of word combinations. */
import java.util.*;
import java.io.*;
public class Board {
	private WordList list;
	private String[][] board;
	
	public Board(WordList words, int scale) throws FileNotFoundException{
		//This is the constructor, where the board is populated, and makes a copy of a WordList.
		this.list = words;
		this.board = new String[scale][scale];
		for (int i = 0; i <this.board.length; i++) {
			for (int h = 0; h <this.board[i].length; h++) {
				Scanner scanner = new Scanner(new File("WordList.txt"));
				Random random = new Random();
				int num = random.nextInt(26)*2+1;
				String thing = "";
				for (int s = 1; s<=num; s++) {
					thing = scanner.nextLine();
				}
				int word = wordCount(thing);
				Scanner scan = new Scanner(thing);
				Random rand = new Random();
				int number = rand.nextInt(word)+1;
				String choice = "";
				for (int e = 1; e<= number; e++) {
					choice = scan.next();
				}
				int charIndex = random.nextInt(choice.length());
				this.board[i][h] = choice.charAt(charIndex)+"";
			}
		}
		
	}
	
	private int wordCount(String h){
		//This method count's the number of words a string has, despite the number of spaces.
	    int count = 0;
	    int g = 0;
	    for (int i = 0; i < h.length(); i++) {
	        
	        if (h.charAt(i) != ' '&&g==0) {
	            count++;
	            g+=1;
	        }
	        else if (h.charAt(i) == ' '){
	            g=0;
	        }
	    }
	    return count;
	}
	
	public ArrayList<String> find(){
		// This is the public method, where the recursive searching starts.
		ArrayList<String> all = new ArrayList<String>();
		int[][] markers = new int[this.board.length][this.board.length];
		for (int i = 0; i < this.board.length; i++) {
			for (int b = 0; b <this.board[i].length; b++) {
				recursive(i, b, "", markers, all); 
			}
		}
		
		return all;
	}
	
	private void recursive(int row, int col, String word, int[][] marked, ArrayList<String> words) {
		// This is the recursive method that searches and backtracks through the board.
		if (row<0||col<0||row>=marked.length||col>=marked.length) {
			return;
		}
		if (marked[row][col]==1) {
			return;
		}
		if (word.length()>= this.list.getLongestWordLength()) {
			return;
		}
		word+=this.board[row][col];
		marked[row][col]=1;
		if (this.list.contains(word.toUpperCase())&&word.length() >= this.list.get(0).length()&&
			!words.contains(word.toUpperCase())){
			words.add(word.toUpperCase());			
		}
		for (int i = -1; i<=1; i++) {
			for (int l = -1; l<=1; l++) {
				recursive(row+i, col+l, word, marked, words);
			}
		}
		
		marked[row][col] = 0;
	}
	
	
	public String toString() {
		// This method turns the board into a string for display purposes.
		String to = "";
		for (String[] a : this.board) {
			for (String b : a) {
				to+= b.toUpperCase()+" ";
			}
			to+= "\n";
		}
		return to;
	}
	
	
}

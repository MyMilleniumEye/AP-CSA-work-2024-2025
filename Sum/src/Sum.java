/*Sameer Taticherla's chapter 7 project. 1/6/2025
 This project's function is to take numbers from an input file and then sum up each line.*/
import java.util.*;
import java.io.*;
public class Sum {
	
	public static final int ARRAY_SIZE = 25;
	
	public static void main(String[] args) throws FileNotFoundException {
		// This is the main method where all of the pre-conditions of the functions are met.
		Scanner readFile = new Scanner(new File("sum.txt"));
		int totalLines = 0;
		while (readFile.hasNextLine()) {
			String currentLine = readFile.nextLine();
			Scanner line = new Scanner(currentLine);
			/* Top row is for "carrying numbers", while bottom row is the sum of each number. 
			 The rest are the collection of the arrays of numbers as normal. */
			int[][] addition = new int[tokenCount(currentLine)+2][ARRAY_SIZE];
			assembleAndAdd(addition, currentLine, line);
			String sum = extract(addition[addition.length-1]);
			totalLines++;
			display(currentLine, sum, 1, true);
		}
			display("h","i", totalLines, false);
		readFile.close();

	}
	
	public static int[] stringIntoArray(String number) {
		// This turns a singular int into an array of 25 digits.
		int[] numberArray = new int[ARRAY_SIZE];
		int c = 0;
		for (int i = ARRAY_SIZE-number.length(); i<= ARRAY_SIZE-1;i++) {
			int letter = number.charAt(c);
			c++;
			numberArray[i]= letter-48;
		}
		
		return numberArray;
	}
	
	public static int tokenCount(String Line){
		// This method returns how many tokens are in each line so we know how many rows the multi-dimensional array should have.
	    int count = 0;
	    int space = 0;
	    for (int i = 0; i < Line.length(); i++) {
	        
	        if (Line.charAt(i) != ' '&&space==0) {
	            count++;
	            space++;
	        }
	        
	        else if (Line.charAt(i) == ' '){
	            space=0;
	        }
	        
	        
	    }
	    
	    return count;
	}
	
	public static void assembleAndAdd(int[][] add, String line, Scanner lineReader) {
		//This method assembles the multidimensional array with all of the numbers and then adds all of them.
		for (int i= 1; i < add.length - 1; i++) {
			add[i]= stringIntoArray(lineReader.next());
		}
		
		for (int i = add[1].length-1; i>=0; i--) {
			int columnSum = 0; 
			int carry = 0;
			for (int j = 0; j<add.length-1;j++) {
				columnSum+=add[j][i];
			}
			
			while(columnSum>=10) {
				carry++;
				columnSum-=10;
			}
			
			if (i >= 1) {
				add[0][i-1]=carry;
			}
			
			add[add.length-1][i] = columnSum;
		}
		
	}
	
	public static String extract(int[] numero) {
		// This method takes the 2d array with the sum of all the numbers, lops off the 0s at the front and turns it into a string.
		String number = "";
		boolean resume = true;
		for (int digit: numero) {
			number+=digit;
			
		}
		
		String finalNumber = "";
		int c= 0;
		while(resume) {
			if(number.charAt(c) == '0') {
				c++;
				finalNumber = number.substring(c);
				if (finalNumber.length()==1) {
					resume = false;
				}
				
			}
			
			else {
				resume = false;
			}
			
			
		}
		
		return finalNumber;
	}
	
	public static void display(String line, String total, int lineCount, boolean isntDone) {
		// This method displays the sum of each line and the total number of lines.
		if(isntDone) {
			Scanner lineReader = new Scanner(line);
			String currentNumber = lineReader.next();
			System.out.print(currentNumber);
			while (lineReader.hasNext()) {
				currentNumber = lineReader.next();
				System.out.print(" + "+ currentNumber);
			}
			
			System.out.println(" = "+total);
			lineReader.close();
		}
		else {
			System.out.println("Total lines = "+lineCount);
		}
	}
	
}

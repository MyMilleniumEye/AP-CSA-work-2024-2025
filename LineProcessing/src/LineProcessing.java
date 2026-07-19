/* Sameer Taticherla's File processing activity. 12/12/204
 This project's function is to sum the total of each int in a line and save that in a seperate file. */
import java.io.*;
import java.util.*;
public class LineProcessing {
	public static void main(String[] args) throws FileNotFoundException{
		System.out.println("Hello! I'll add all the numbers in each line now.");
		Scanner input = new Scanner(new File("numbers.txt"));
		PrintStream saver = new PrintStream("savedNumbers.txt");
		int total = 0;
		while(input.hasNextLine()) {
			int lineTotal = 0;
			String current = input.nextLine();
			Scanner line = new Scanner(current);
			while(line.hasNextInt()) {
				int currentNum = line.nextInt();
				lineTotal += currentNum;
				total += currentNum;
				System.out.print(currentNum+" ");
				saver.print(currentNum+" ");
			}
			
			System.out.println("= "+lineTotal);
			saver.println("= "+lineTotal);
		}
		
		System.out.println("Total = "+total);
		saver.println("Total = "+total);
	}

}

/* Sameer Taticherla's Chapter 2 PP A.
10/21/2024.
The function of this project is to greet the user by taking their personal details.
 */
/// This line imports the util package, which contains several useful functions for this project.
import java.util.*;
public class Greetings {

	public static void main(String[] args) {
		// This scanner is used throughout the code to get inputs from the user.
		Scanner input = new Scanner(System.in);
		// The code to get the first name of the user.
		System.out.println("Please enter your first name:");
		String firstName = input.next();
		// The code to get the last name of the user.
		System.out.println("Please enter your last name:");
		String lastName = input.next();
		// The code to get the year of birth of the user.
		System.out.println("Please enter your year of birth:");
		int birthYear = input.nextInt();
		// Calculating the current year
		int currentYear = (Calendar.getInstance().get(Calendar.YEAR));
		// Asembling it all (the greeting was too long, so I split it across 2 print lines).
		System.out.print("Greetings, "+firstName.toUpperCase().charAt(0)+". "+lastName.toUpperCase().charAt(0)+lastName.substring(1).toLowerCase());
		System.out.print("! You are about " + (currentYear-birthYear)+" years old.");
	}

}

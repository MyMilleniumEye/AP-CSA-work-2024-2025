/* Sameer Taticherla's Chapter 2 PP B.
10/24/2024.
The function of this project is to calculate the interest of a saving account that compounds annually.
 */
// This import java.util line gives us access to make scanners and take a user's input.
import java.util.*;
public class Interest {

	public static void main(String[] args) {
		/* This is the main method, a central hub and where all the functions' return values are stored and passed
		 onto the the result method. */
		Scanner input = new Scanner(System.in);
		double initInvest = findInitInvest(input);
		double annual = findAnnual(input);
		int years = findYears(input);
		double interest = findInterest(input); 
		result(initInvest, annual, years, interest);
	}
	
	public static double findInitInvest(Scanner A) {
		//This method takes a scanner as a parameter, takes an input from the user and returns the initial investment.
		System.out.println("Enter your initial investment:");
		return A.nextDouble();
	}
	
	public static double findAnnual(Scanner A) {
		//This method takes a scanner as a parameter, takes an input from the user and returns the annual deposit.
		System.out.println("Enter your annual deposit:");
		return A.nextDouble();
	}
	
	public static int findYears(Scanner A) {
		/*This method takes a scanner as a parameter, takes an input from the user and returns the ammount of years this savings 
		 account will be open for. */
		System.out.println("Enter number of Years:");
		return A.nextInt();
	}
	
	public static double findInterest(Scanner A) {
		//This method takes a scanner as a parameter, takes an input from the user and returns the interest rate of the savings account.
		System.out.println("Enter interest rate:");
		return (A.nextDouble()) / 100; 
	}

	public static void result(double initInvest, double annual, int years, double interest) {
		// This method takes all of the stored imput of the user and calculates the balence in each year.
		System.out.println("Year Interest Deposit Balence");
		System.out.println("start\t\t\t"+initInvest);
		double interestPerYear =((int)((initInvest * interest) * 100)) / 100.0;
		double total = ((int) ((interestPerYear + annual + initInvest) * 100)) / 100.0;
		for (int i = 1; i <= years; i++) {
			System.out.print(i + "\t");
			System.out.print(interestPerYear + "\t");
			System.out.print(annual + "\t");
			System.out.println(total);
			interestPerYear =((int)((total * interest) * 100)) / 100.0;
			total = ((int) ((interestPerYear + annual + total) * 100)) / 100.0;
		}
		
	}
	
}

/* Sameer aticherla's Chapter 2 PP.
9/27/2024.
The function of this project is to print a scalable ASCII art of the Seattle Space Needle.
 */

public class SpaceNeedle {
	
	// This Variable is used through out the project as the scale of how big the output should be.
	public static final int SCALE_VALUE = 4;
	
	public static void main(String[] args) {
		//This is the main method, where all of the functions covering individual pieces of the Space needle are called.
		point();
		upper();
		lower();
		point();
		column();
		upper();
	}
	
	public static void point() {
		// This method is use to make the tip of the tower and also is used in the center of the tower as well.
		
		for (int m = 1; m<=SCALE_VALUE; m++) {
			
			for (int i = 1; i <= SCALE_VALUE*3; i++) {
				// This forloop makes the spaces to format this piece
				System.out.print(" ");
			}
			
			// This piece produces the tip
			System.out.print("||");
			System.out.println();
		}
	}
	
	public static void upper() {
		// This method's use is to display the viewing area, and is also used at the base.
		int colonAmount = 0;
		int spaceAmount = 3 * (SCALE_VALUE - 1);
		
		for (int m = 1; m <= SCALE_VALUE; m++) {
			for (int i = 1; i <= spaceAmount; i++) {
				// This forloop makes the spaces to format this piece

				System.out.print(" ");
			}
			
			System.out.print("__/");
			for (int i = 1; i<=colonAmount; i++) {
				// This forloop prints out colons for added detail
				System.out.print(":");
			}
			
			System.out.print("||");
			for (int i = 1; i<=colonAmount; i++) {
				System.out.print(":");
			}
			
			System.out.print("\\__");
			System.out.println();
			colonAmount+=3;
			spaceAmount-=3;

		}
		
		System.out.print("|");
		
		for (int i = 1; i <= SCALE_VALUE*6; i++) {
			// This forloop makes the base with quotes.
			System.out.print("\"");
		}
		
		System.out.print("|");
		System.out.println();
	}
	
	public static void lower() {
		// This method makes the lower half of the viewing area.
		int amountOfSpaces = 0;
		int numberOfSpikes = (3*SCALE_VALUE)-1; 
		for (int m =1; m<=SCALE_VALUE; m++) {
			for (int i = 1; i <= amountOfSpaces; i++) {
				// This forloop makes the spaces to format this piece
				System.out.print(" ");
			}
			
			amountOfSpaces +=2;
			System.out.print("\\_");
			for (int i = 1; i<= numberOfSpikes; i++) {
				// This forloop makes the spikes (/\) for extra detail.
				System.out.print("/\\");
				
			}
			
			numberOfSpikes -=2;
			System.out.print("_/");
			System.out.println("");
		}
	} 
	
	public static void column() {
		// This method makes the bulk of the Space Needle, the tower/column that makes it so tall.
		for (int m = 1; m <= SCALE_VALUE*SCALE_VALUE; m++) {
			for (int i = 1; i <= 2*SCALE_VALUE+1; i++) {
				// This forloop makes the spaces to format this piece				
				System.out.print(" ");
			}
			
			System.out.print("|");
			for (int i = 1; i <= SCALE_VALUE-2; i++) {
				// This forloop makes percent symbols for extra detail in the tower
				System.out.print("%");
			}
			
			System.out.print("||");
			for (int i = 1; i <= SCALE_VALUE-2; i++) {
				System.out.print("%");
			}
			
			System.out.print("|");
			System.out.println();
		}
	}
}

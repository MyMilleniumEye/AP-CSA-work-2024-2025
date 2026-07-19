/* Sameer aticherla's Chapter 2 PP Part 2.
10/3/2024.
The function of this project is to print a scalable ASCII art of triangles.
 */


public class Triangle {
	// This variable will dictate the scale of the triangles throughout the project
	public static final int STRETCH_VALUE = 4;
	
	public static void main(String[] args) {
		for (int i = 1; i<= STRETCH_VALUE; i++) {
			// This forloop controls the layers of the pyramid.
			for (int o =STRETCH_VALUE; o>=1; o--) {
				//This one controls how many triangles are in each pyramid.
				for (int k =1; k<= STRETCH_VALUE-i+1; k++) {
					//This one controls the amount of spaces and slashes in each triangle
					for (int m =1; m<=o; m++) {
						System.out.print("/");
					}
					for (int m=STRETCH_VALUE; m-o>0; m--) {
						System.out.print(" ");
					}
				}
				System.out.println();
			}
		}
	}

}
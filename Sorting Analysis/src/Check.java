/* Sameer Taticherla's Chp 13 project 5/22/2025
This progam's function is to check if an array is in order */
public class Check {

	public boolean isInOrder(int[] a) {
		//This method checks if an array is in order
		for (int i = 1; i<a.length; i++) {
			if (a[i]<a[i-1]) {
				return false;
			}
			
		}
		
		return true;
	}

}

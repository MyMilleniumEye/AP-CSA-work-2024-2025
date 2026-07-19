/* Sameer Taticherla's Chp 13 project 5/22/2025
This progam's function is to simulate an insertion sort */
public class InsertionSort implements ISorter{
	private int comp = 0;
	private int move = 0;
	
	@Override
	public ISortStats sort(int[] a) {
		//This method sorts the array and return the statstics of the run time.
		long s = System.nanoTime();
		for (int i = 1; i<a.length; i++) {
			swap(i, a);
		}
		long e = System.nanoTime();
		SortStats t = new SortStats("InsertionSort", a.length, comp, move, Math.abs(s-e));
		return t;
	}
	
	private void swap(int index, int[] a) {
		//This method sends the value of index i to the end of the sorted portion of array a.
		boolean done = false;
		int i = index;
		while(!done) {
			comp++;
			if (a[i]>a[i-1]) {
				done = true;
			}
			else {
				
				move++;
				int c = a[i];
				a[i] = a[i-1];
				a[i-1] = c;
				if (i!=1) {
					i--;
				}
				else {
					done = true;
				}
				
			}
		}		
	}

}

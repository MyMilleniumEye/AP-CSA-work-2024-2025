/* Sameer Taticherla's Chp 13 project 5/22/2025
This progam's function is to simulate a bubble sort */
public class BubbleSort implements ISorter{

	@Override
	public ISortStats sort(int[] a) {
		//This method sorts the array and return the statstics of the run time.
		long start = System.nanoTime();
		int comp = 0;
		int moves = 0;
		boolean sorted = false;
		while (!sorted) {
			int c = 0;
			for (int i = 0; i< a.length-1; i++) {
				comp++;
				if (a[i] > a[i+1]) {
					swap(i, a);
					moves++;
					c++;
				}
			}
			if (c==0) {
				sorted = true;
			}
		}
		long end = System.nanoTime();
		SortStats t = new SortStats("BubbleSort", a.length, comp, moves, Math.abs(start-end));
		return t;
	}
	
	private void swap(int i, int[] a) {
		//This method swaps the values of index i and i+1 in array a.
		int b = a[i];
		a[i] = a[i+1];
		a[i+1] = b;
	}

	
}

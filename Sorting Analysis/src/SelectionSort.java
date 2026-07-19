/* Sameer Taticherla's Chp 13 project 5/22/2025
This progam's function is to simulate a selection sort */
public class SelectionSort implements ISorter{

	@Override
	public ISortStats sort(int[] a) {
		//This method sorts the array and return the statstics of the run time.
		long st = System.nanoTime();
		int comp = 0;
		int move = 0;
		for (int i = 0; i< a.length; i++) {
			int min = i;
			for (int k = i; k< a.length; k++) {
				comp++;
				if (a[k]<a[min]) {
					move++;
					min = k;
				}
			}
			swap(i, min, a);
		}
		long en = System.nanoTime();
		SortStats s = new SortStats("SelectionSort", a.length, comp, move, Math.abs(st-en));
		return s;
	}
	
	private void swap(int i, int k, int[] a) {
		//This method swaps the values of index i and k in array a.
		int b = a[i];
		a[i] = a[k];
		a[k] = b;
	
	}

}

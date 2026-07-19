/* Sameer Taticherla's Chp 13 project 5/22/2025
This progam's function is to simulate a merge sort */
import java.util.*;
public class MergeSort implements ISorter{

	private int comp = 0;
	private int move = 0;
	
	public int[] cut(int[] a) {
		//This method recusrively cuts the arrays in half.
		if(a.length <=1) {
			return a;
		}
		else {
			int mid = a.length/2;
			int[] left = Arrays.copyOfRange(a, 0, mid);
			int[] right = Arrays.copyOfRange(a, mid, a.length);
			left = cut(left);
			right = cut(right);
			return swap(left, right);
		}
	}
	
	private int[] swap(int[] left, int[] right) {
		//This method compares bits of arrays and sees which goes first.
		ArrayList<Integer> finals = new ArrayList<Integer>();
		int lIndex = 0;
		int rIndex = 0;
		while(lIndex<left.length && rIndex<right.length) {
			comp++;
			if(left[lIndex]<= right[rIndex]) {
				move++;
				finals.add(left[lIndex]);
				lIndex++;
			}
			else {
				move++;
				finals.add(right[rIndex]);
				rIndex++;
			}
		}
		while(lIndex<left.length) {
			move++;
			finals.add(left[lIndex]);
			lIndex++;
		}
		while(rIndex<right.length) {
			move++;
			finals.add(right[rIndex]);
			rIndex++;
		}
		int[] returning = new int[finals.size()];
		for (int i = 0; i<returning.length; i++) {
			returning[i] = finals.get(i);
		}
		return returning;
	}

	@Override
	public ISortStats sort(int[] a) {
		//This method sorts the array and return the statstics of the run time.
		long s = System.nanoTime();
		int[] b = cut(a);
		long e = System.nanoTime();
		return new SortStats("MergeSort", b.length, comp, move, Math.abs(s-e));
	}
}
	

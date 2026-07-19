import java.util.*;
public class Merge {
	private int[] sort;
	
	public Merge(int[] d) {
		this.sort = d;
	}
	
	public int[] mergeSort(int[] d) {
		if(d.length <=1) {
			return d;
		}
		else {
			int mid = d.length/2;
			int[] left = Arrays.copyOfRange(d, 0, mid);
			int[] right = Arrays.copyOfRange(d, mid, d.length);
			left = mergeSort(left);
			right = mergeSort(right);
			return antalagi(left, right);
		}
	}
	
	private int[] antalagi(int[] left, int[] right) {
		ArrayList<Integer> finals = new ArrayList<Integer>();
		int lIndex = 0;
		int rIndex = 0;
		while(lIndex<left.length && rIndex<right.length) {
			if(left[lIndex]<= right[rIndex]) {
				finals.add(left[lIndex]);
				lIndex++;
			}
			else {
				finals.add(right[rIndex]);
				rIndex++;
			}
		}
		while(lIndex<left.length) {
			finals.add(left[lIndex]);
			lIndex++;
		}
		while(rIndex<right.length) {
			finals.add(right[rIndex]);
			rIndex++;
		}
		int[] returning = new int[finals.size()];
		for (int i = 0; i<returning.length; i++) {
			returning[i] = finals.get(i);
		}
		return returning;
	}
}

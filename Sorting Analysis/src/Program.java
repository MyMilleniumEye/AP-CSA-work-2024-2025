/* Sameer Taticherla's Chp 13 project 5/22/2025
This progam's function is to string together all the other programs, and find the average stats for each sorting algorithm. */
import java.util.*;
public class Program {

	public static void main(String[] args) {
		//This is the main method, where all of the sorting algorithms are tested, and their metadata is stored.
		double bubbleNumes = 0; 
		int bubbleMoves = 0;
		int bubbleComps = 0;
		long bubbleNanos = 0;
		double selectionNumes = 0; 
		int selectionMoves = 0;
		int selectionComps = 0;
		long selectionNanos = 0;
		double insertionNumes = 0; 
		int insertionMoves = 0;
		int insertionComps = 0;
		long insertionNanos = 0;
		double mergeNumes = 0; 
		int mergeMoves = 0;
		int mergeComps = 0;
		long mergeNanos = 0;
		
		for (int i = 1; i<=12; i++) {
			int[] h = new int[i+1];
			int num = 1;
			for (int s = 0; s<h.length; s++) {
				h[s] = num;
				num*=2;
			}
			
			int[] r = new int[h.length];
			int[] n = new int[h.length];
			int[] u = new int[h.length];
			int[][] p = reset(h, r, n, u);
			r = p[0];
			n = p[1];
			u = p[2];
			BubbleSort b = new BubbleSort();
			bubbleNumes+=3;
			ISortStats one = b.sort(r);
			bubbleMoves += one.getNumMoves();
			bubbleComps += one.getNumComparisons();
			bubbleNanos += one.getNumNanoseconds();
			ISortStats two = b.sort(n);
			bubbleMoves += two.getNumMoves();
			bubbleComps += two.getNumComparisons();
			bubbleNanos += two.getNumNanoseconds();
			ISortStats three = b.sort(u);
			bubbleMoves += three.getNumMoves();
			bubbleComps += three.getNumComparisons();
			bubbleNanos += three.getNumNanoseconds();
			p = check(h,r,n,u);
			r = p[0];
			n = p[1];
			u = p[2];
			InsertionSort I = new InsertionSort();
			insertionNumes+=3;
			one = I.sort(r);
			insertionMoves += one.getNumMoves();
			insertionComps += one.getNumComparisons();
			insertionNanos += one.getNumNanoseconds();
			two = I.sort(n);
			insertionMoves += two.getNumMoves();
			insertionComps += two.getNumComparisons();
			insertionNanos += two.getNumNanoseconds();
			three = I.sort(u);
			insertionMoves += three.getNumMoves();
			insertionComps += three.getNumComparisons();
			insertionNanos += three.getNumNanoseconds();
			p = check(h,r,n,u);
			r = p[0];
			n = p[1];
			u = p[2];
			SelectionSort S = new SelectionSort();
			selectionNumes+=3;
			one = S.sort(r);
			selectionMoves += one.getNumMoves();
			selectionComps += one.getNumComparisons();
			selectionNanos += one.getNumNanoseconds();
			two = S.sort(n);
			selectionMoves += two.getNumMoves();
			selectionComps += two.getNumComparisons();
			selectionNanos += two.getNumNanoseconds();
			three = S.sort(u);
			selectionMoves += three.getNumMoves();
			selectionComps += three.getNumComparisons();
			selectionNanos += three.getNumNanoseconds();
			p = check(h,r,n,u);
			r = p[0];
			n = p[1];
			u = p[2];
			MergeSort m = new MergeSort();
			mergeNumes+=3;
			one = m.sort(r);
			mergeMoves += one.getNumMoves();
			mergeComps += one.getNumComparisons();
			mergeNanos += one.getNumNanoseconds();
			two = m.sort(n);
			mergeMoves += one.getNumMoves();
			mergeComps += one.getNumComparisons();
			mergeNanos += one.getNumNanoseconds();
			three = m.sort(u);
			mergeMoves += one.getNumMoves();
			mergeComps += one.getNumComparisons();
			mergeNanos += one.getNumNanoseconds();
		}
		
		System.out.println("\nAverage MetaData:");
		System.out.println("    BubbleSort:");
		System.out.println("        Average comparisons: "+String.format("%.2f", (double) bubbleComps / bubbleNumes));
		System.out.println("        Average moves: "+String.format("%.2f", (double) bubbleMoves / bubbleNumes));
		System.out.println("        Average nanoseconds: "+String.format("%.2f", (double) bubbleNanos / bubbleNumes));
		System.out.println("    InsertionSort:");
		System.out.println("        Average comparisons: "+String.format("%.2f", (double) insertionComps / insertionNumes));
		System.out.println("        Average moves: "+String.format("%.2f", (double) insertionMoves / insertionNumes));
		System.out.println("        Average nanoseconds: "+String.format("%.2f", (double) insertionNanos / insertionNumes));
		System.out.println("    SelectionSort:");
		System.out.println("        Average comparisons: "+String.format("%.2f", (double) selectionComps / selectionNumes));
		System.out.println("        Average moves: "+String.format("%.2f", (double) selectionMoves / selectionNumes));
		System.out.println("        Average nanoseconds: "+String.format("%.2f", (double) selectionNanos / selectionNumes));
		System.out.println("    MergeSort:");
		System.out.println("        Average comparisons: "+String.format("%.2f", (double) mergeComps / mergeNumes));
		System.out.println("        Average moves: "+String.format("%.2f", (double) mergeMoves / mergeNumes));
		System.out.println("        Average nanoseconds: "+String.format("%.2f", (double) mergeNanos / mergeNumes));
		
		bubbleNumes = 0; 
		bubbleMoves = 0;
		bubbleComps = 0;
		bubbleNanos = 0;
		selectionNumes = 0; 
		selectionMoves = 0;
		selectionComps = 0;
		selectionNanos = 0;
		insertionNumes = 0; 
		insertionMoves = 0;
		insertionComps = 0;
		insertionNanos = 0;
		mergeNumes = 0; 
		mergeMoves = 0;
		mergeComps = 0;
		mergeNanos = 0;
		
		int[] h = new int[4096];
		for (int i = 0; i<=4095; i++) {
			h[i] = i;
		}
		int[] r = new int[h.length];
		int[] n = new int[h.length];
		int[][] p = reset(h, r, n);
		r = p[0];
		n = p[1];

		BubbleSort b = new BubbleSort();
		bubbleNumes+=2;
		ISortStats one = b.sort(r);
		bubbleMoves += one.getNumMoves();
		bubbleComps += one.getNumComparisons();
		bubbleNanos += one.getNumNanoseconds();
		ISortStats two = b.sort(n);
		bubbleMoves += two.getNumMoves();
		bubbleComps += two.getNumComparisons();
		bubbleNanos += two.getNumNanoseconds();
		p = check(h,r,n);
		r = p[0];
		n = p[1];
		InsertionSort I = new InsertionSort();
		insertionNumes+=2;
		one = I.sort(r);
		insertionMoves += one.getNumMoves();
		insertionComps += one.getNumComparisons();
		insertionNanos += one.getNumNanoseconds();
		two = I.sort(n);
		insertionMoves += two.getNumMoves();
		insertionComps += two.getNumComparisons();
		insertionNanos += two.getNumNanoseconds();
		p = check(h,r,n);
		r = p[0];
		n = p[1];
		SelectionSort S = new SelectionSort();
		selectionNumes+=2;
		one = S.sort(r);
		selectionMoves += one.getNumMoves();
		selectionComps += one.getNumComparisons();
		selectionNanos += one.getNumNanoseconds();
		two = S.sort(n);
		selectionMoves += two.getNumMoves();
		selectionComps += two.getNumComparisons();
		selectionNanos += two.getNumNanoseconds();
		p = check(h,r,n);
		r = p[0];
		n = p[1];
		MergeSort m = new MergeSort();
		mergeNumes+=2;
		one = m.sort(r);
		mergeMoves += one.getNumMoves();
		mergeComps += one.getNumComparisons();
		mergeNanos += one.getNumNanoseconds();
		two = m.sort(n);
		mergeMoves += one.getNumMoves();
		mergeComps += one.getNumComparisons();
		mergeNanos += one.getNumNanoseconds();
		
		System.out.println("\nAverage MetaData:");
		System.out.println("    BubbleSort:");
		System.out.println("        Average comparisons: "+String.format("%.2f", (double) bubbleComps / bubbleNumes));
		System.out.println("        Average moves: "+String.format("%.2f", (double) bubbleMoves / bubbleNumes));
		System.out.println("        Average nanoseconds: "+String.format("%.2f", (double) bubbleNanos / bubbleNumes));
		System.out.println("    InsertionSort:");
		System.out.println("        Average comparisons: "+String.format("%.2f", (double) insertionComps / insertionNumes));
		System.out.println("        Average moves: "+String.format("%.2f", (double) insertionMoves / insertionNumes));
		System.out.println("        Average nanoseconds: "+String.format("%.2f", (double) insertionNanos / insertionNumes));
		System.out.println("    SelectionSort:");
		System.out.println("        Average comparisons: "+String.format("%.2f", (double) selectionComps / selectionNumes));
		System.out.println("        Average moves: "+String.format("%.2f", (double) selectionMoves / selectionNumes));
		System.out.println("        Average nanoseconds: "+String.format("%.2f", (double) selectionNanos / selectionNumes));
		System.out.println("    MergeSort:");
		System.out.println("        Average comparisons: "+String.format("%.2f", (double) mergeComps / mergeNumes));
		System.out.println("        Average moves: "+String.format("%.2f", (double) mergeMoves / mergeNumes));
		System.out.println("        Average nanoseconds: "+String.format("%.2f", (double) mergeNanos / mergeNumes));
	}
	
	
	
	public static int[] reverse(int[] a) {
		//This method returns the reversed array a.
		ArrayList<Integer> arr = new ArrayList<Integer>();
		for (int i = a.length-1; i>=0; i--) {
			arr.add(a[i]);
		}
		int[] ans = new int[arr.size()];
		for (int i = 0; i< arr.size(); i++){
			ans[i] = arr.get(i);
		}
		
		return ans;
	}
	
	public static int[][] reset(int[] h, int[] r, int[] n, int[] u) {
		// This method resets the values of r,n, and u, based on the values of h. It returns a 2d array with r,n, and u as the values.
		// r is the reverse, n is the not changed, and u is the shuffled version.
		r = reverse(h);
		n = h;
		ArrayList<Integer> o = new ArrayList<Integer>();
		for (int j:h) {
			o.add(j);
		}
		Collections.shuffle(o);;
		u = new int[o.size()];
		for (int y = 0; y< o.size(); y++){
			u[y] = o.get(y);
		}
		int[][] placeHolder = {r,n,u};
		return placeHolder;
	}
	
	public static int[][] check(int[] h, int[] r, int[] n, int[] u) {
		//This method checks if r,n, and u are in order, and then resets their values.
		Check c = new Check();
		if (!(c.isInOrder(r)&&c.isInOrder(n)&&c.isInOrder(u))) {
			System.exit(1);
		}
		return reset(h,r,n,u);
	}
	public static int[][] check(int[] h, int[] r, int[] n) {
		//This is an overloaded version of the other check method, to match the 2nd test case.
		Check c = new Check();
		if (!(c.isInOrder(r)&&c.isInOrder(n))) {
			System.exit(1);
		}
		return reset(h,r,n);
	}
	public static int[][] reset(int[] h, int[] r, int[] n) {
		//This is an overloaded version of the other reset method, to match the 2nd test case.
		// r is the reverse, n is the not changed
		r = reverse(h);
		n = h;
		ArrayList<Integer> o = new ArrayList<Integer>();
		for (int j:h) {
			o.add(j);
		}
		Collections.shuffle(o);;
		int[][] placeHolder = {r,n};
		return placeHolder;
	}
	
}

import java.util.*;
public class Main {
	public static void main(String[] args) {
		int[] sorted = {3, 2, 9, 6, 5};
		Bubble a = new Bubble(sorted);
		System.out.println(Arrays.toString(a.bubbleSort()));
		int[] trie = {23, 42, 4,  16, 8, 15};
		Selection b = new Selection(trie);
		System.out.println(Arrays.toString(b.selectionSort()));
		int[] ordenado = {5,2,1,3,6,4};
		Insertion c = new Insertion(ordenado);
		System.out.println(Arrays.toString(c.insertionSort()));
		int[] taxinomimeno = {5,2,1,3,6,4};
		Merge d = new Merge(taxinomimeno);
		System.out.println(Arrays.toString(d.mergeSort(taxinomimeno)));
	}
}

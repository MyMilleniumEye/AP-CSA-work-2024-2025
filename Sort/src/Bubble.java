public class Bubble {
	private int[] sort;
	
	public Bubble(int[] a) {
		sort = a;
	}
	
	public int[] bubbleSort() {
		
		boolean sorted = false;
		while (!sorted) {
			int c = 0;
			for (int i = 0; i< this.sort.length-1; i++) {
				if (this.sort[i] > this.sort[i+1]) {
					swap(i);
					c++;
				}
			}
			if (c==0) {
				sorted = true;
			}
		}
		return this.sort;
	}
	
	private void swap(int i) {
		int a = this.sort[i];
		this.sort[i] = this.sort[i+1];
		this.sort[i+1] = a;
	}
}

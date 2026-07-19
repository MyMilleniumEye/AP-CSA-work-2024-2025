public class Selection {
	private int[] sort;
	
	public Selection(int[] b) {
		this.sort = b;
	}
	
	public int[] selectionSort() {
		
		for (int i = 0; i< this.sort.length; i++) {
			
			int min = i;
			for (int k = i; k< this.sort.length; k++) {
				if (this.sort[k]<this.sort[min]) {
					min = k;
				}
			}
			echanger(i, min);
		}
		return this.sort;
	}
	
	private void echanger(int i, int k) {
		int b = this.sort[i];
		this.sort[i] = this.sort[k];
		this.sort[k] = b;
	}
}

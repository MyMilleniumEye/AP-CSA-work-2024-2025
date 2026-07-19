
public class Insertion {
	private int[] sort;
	public Insertion(int[] c) {
		this.sort = c;
	}
	
	public int[] insertionSort(){
		for (int i = 1; i<this.sort.length; i++) {
			intercambio(i);
		}
		return this.sort;
	}
	private void intercambio(int index) {
		boolean done = false;
		int i = index;
		while(!done) {
			if (this.sort[i]>this.sort[i-1]) {
				done = true;
			}
			else {
				int c = this.sort[i];
				this.sort[i] = this.sort[i-1];
				this.sort[i-1] = c;
				if (i!=1) {
					i--;
				}
				
			}
		}		
	}
}

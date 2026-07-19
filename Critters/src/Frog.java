
public class Frog extends Bird implements Critter{
	private char identify;
	
	public Frog() {
		identify = 'F';

	}
	public char getChar() {
		return this.identify;
	}
	
	public int getMove(CritterInfo info) {
		return 3 * super.getMove(null);
	}
}
	


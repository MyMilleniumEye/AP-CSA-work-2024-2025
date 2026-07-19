
public class Bird implements Critter{
	private char identify;
	
	public Bird() {
		identify = 'B';
	}
	
	public char getChar() {
		return this.identify;
	}
	
	public int getMove(CritterInfo info) {
		double determine = Math.random();
		if (determine> 0.75) {
			return this.NORTH;
		}
		else if (determine> 0.5) {
			return this.SOUTH;
		}
		else if (determine> 0.25) {
			return this.EAST;
		}
		else {
			return this.WEST;
		}
	}
}

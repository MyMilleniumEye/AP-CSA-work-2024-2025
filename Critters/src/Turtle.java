
public class Turtle implements Critter{
	private char identify;
	private int counter;
	
	public Turtle() {
		identify = 'T';
		counter = 0;
	}
	
	public char getChar() {
		return identify;
	}
	
	public int getMove(CritterInfo info) {
		if (this.counter == 0) {
			this.counter++;
			return 5 * this.SOUTH;
		}
			
		else if (this.counter == 1) {
			this.counter++;
			return 5*this.WEST;
		}
		
		else if (this.counter == 2) {
			this.counter++;
			return 5*this.NORTH;
		}
		else {
			this.counter = 0;
			return 5*this.EAST;
		}
		
	}
}

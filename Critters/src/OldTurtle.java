
public class OldTurtle extends Turtle {
	private char identify;
	
	public OldTurtle() {
		identify = 'O';
	}
	
	public char getChar() {
		return identify;
	}
	
	public int getMove(CritterInfo info) {
		double random = Math.random();
		if(random<0.5) {
			return super.getMove(null);
		}
		else {
			return this.CENTER;
		}
	}
}


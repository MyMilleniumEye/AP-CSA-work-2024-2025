
public class Wolf implements Critter{
	private char identify;
	private int counter;
	private boolean way;
	
	public Wolf() {
		identify = 'w';
		counter = 0;
		double a = Math.random();
		way = a<0.5;
	}
	
	public char getChar() {
		return identify;
	}
	
	public int getMove(CritterInfo info) {
		if(info.getNeighbor(this.NORTH)!='.'&&info.getNeighbor(this.NORTH)!='w') {
			return this.NORTH;
		}
		else if(info.getNeighbor(this.SOUTH)!='.'&&info.getNeighbor(this.SOUTH)!='w') {
			return this.SOUTH;
		}
		else if(info.getNeighbor(this.EAST)!='.'&&info.getNeighbor(this.EAST)!='w') {
			return this.EAST;
		}
		else if(info.getNeighbor(this.WEST)!='.'&&info.getNeighbor(this.WEST)!='w') {
			return this.WEST;
		}
		else {
			if (this.way) {
				if (this.counter == 0) {
					this.counter ++;
					return this.NORTH;
				}
				else {
					this.counter--;
					return this.EAST;
				}
			}
			else {
				if (this.counter == 0) {
					this.counter ++;
					return this.NORTH;
				}
				else {
					this.counter--;
					return this.WEST;
				}
			}
		}
	}
	
}

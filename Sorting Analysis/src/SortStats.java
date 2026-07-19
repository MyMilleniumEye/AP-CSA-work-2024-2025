/* Sameer Taticherla's Chp 13 project 5/22/2025
This progam's function is to display the statistics of each runtime of sorting */
public class SortStats implements ISortStats{
	private String algorithm;
	private int NumItems;
	private int NumComparisons;
	private int NumMoves;
	private long NumNanoseconds;
	
	public SortStats(String a, int items, int comparisons, int moves, long nanoseconds) {
		this.algorithm = a;
		this.NumItems = items;
		this.NumComparisons = comparisons;
		this.NumMoves = moves;
		this.NumNanoseconds = nanoseconds;
	}

	@Override
	public String getAlgorithm() {
		return this.algorithm;
	}

	@Override
	public int getNumItems() {
		return this.NumItems;
	}

	@Override
	public int getNumComparisons() {
		return this.NumComparisons;
	}

	@Override
	public int getNumMoves() {
		return this.NumMoves;
	}

	@Override
	public long getNumNanoseconds() {
		return this.NumNanoseconds;
	}
	
	public String toString() {
		String to = "Algorithm: <"+this.algorithm+"> \n";
		to += "NumItems: <"+this.NumItems+"> \n";
		to += "NumComparisons: <"+this.NumComparisons+"> \n";
		to += "NumMoves: <"+this.NumMoves+"> \n";
		return to + "NumNanoseconds: <"+this.NumNanoseconds+">";
		
	}

}

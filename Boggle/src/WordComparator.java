/* Sameer Taticherla's Chp 12. PP 4/14/2025
This program's function is to make the list of words found sortable. */
import java.util.*;
public class WordComparator implements Comparator<String>{

	@Override
	public int compare(String string, String otherString) {
		/* This method checks first if a string is shorter 
		or longer than another, and then sorts alphabetically.*/
		int c = otherString.length() - string.length();
		if (c != 0) {
			return c;
		}
		return string.compareTo(otherString);
	}

}

/*Sameer Taticherla's Text processing activity.
The function of this program is to create a class mimicking the Character Class.
 */
public class TextProcessor {
	public static void main(String[] args) {
		//The main method with all the tests
		System.out.println(isLowerCase('h'));
		System.out.println(isLowerCase('G'));
		System.out.println(toUpperCase('f'));
		System.out.println(toUpperCase('O'));
		System.out.println(toUpperCase("Happy Diwali"));
		System.out.println(toUpperCase("HGHJFK"));
		System.out.println(compareToIgnoreCase("Hel", "hello"));
		System.out.println(compareToIgnoreCase("Hello", "hello"));
		System.out.println(compareToIgnoreCase("Hello", "hel"));
		System.out.println(compareToIgnoreCase("Hello", "egg"));
	}
	
	public static boolean isLowerCase(char c) {
		// This method checks if a character is lowercase.
		if (c>='a'&&c<='z') {
			return true;
		}
		else {
			return false;
		}
	}
	
	public static char toUpperCase(char c) {
		// This method makes a character uppercase.
		if (c>='a'&&c<='z') {
			c-=' ';
			return c;
		}
		else {
			return c;
		}
	}
	
	public static String toUpperCase(String s) {
		//This makes an entire string uppercase.
		int length = s.length();
		String h = "";
		for (int i=0; i<=length-1; i++) {
			h+=toUpperCase(s.charAt(i));
		}
		return h;
	}
	
	public static int compareToIgnoreCase(String s, String t) {
		// This method compares two strings, and gives a score based on how related they are. 
		String newS="";
		String newT="";
		for (int i=0; i<=s.length()-1; i++) {
			if (s.charAt(i)>='a'&&s.charAt(i)<='z') {
				newS+=s.charAt(i);
			}
			else {
				char c = (char) (s.charAt(i)+' ');
				newS+=c;
			}
		}
		for (int i=0; i<=t.length()-1; i++) {
			if (t.charAt(i)>='a'&&t.charAt(i)<='z') {
				newT+=t.charAt(i);
			}
			else {
				char y = (char) (t.charAt(i)+' ');
				newT+=y;
			}
		}
		int LowerLength =0;
		if (newS.length()<=newT.length()) {
			LowerLength +=newS.length();
		}
		else if (newT.length()<newS.length()) {
			LowerLength += newT.length();
		}
		int actual =0;
		int score = 0;
		int isEqual = 0;
		for (int i =0; i<=LowerLength-1; i++) {
			if( newS.charAt(i)-newT.charAt(i) != 0) {
				if (score == 0) {
					actual += newS.charAt(i)-newT.charAt(i);
					score += 1;
				}
			}
			else {
				isEqual+=1;
			}
		}
		if (isEqual==newS.length()&&isEqual==newT.length()) {
			return 0;
		}
		else if (isEqual==LowerLength) {
			if (newS.length()==LowerLength) {
				return newS.length()-newT.length();
			}
			else {
				return -1*(newT.length()-newS.length());
			}
		}
		else {
			return actual;
		}
	}
}

import java.util.*;
import java.io.*;
public class Main {

	public static void main(String[] args) throws FileNotFoundException{
		System.out.println("\nWelcome to Hacker Central\n");
		System.out.println("You'll take turns \n");
		System.out.println("trying to guess \n");
		System.out.println("this password \n");
		
		boolean play = true;
		Scanner user = new Scanner(System.in);
		do {
			System.out.println("Would you like a easy, medium, or hard password?");
			String choice = user.next().toLowerCase();
			if (!(choice.equals("easy")||choice.equals("medium")||choice.equals("hard"))){
				System.out.println("That won't work!");
			}
			else {
				Random rand = new Random();
				char[] comp_pass = create(choice,rand);
				char[] comp_decrypt = decrypt(rand, comp_pass);
				System.out.println("Here's a pre-started version");
				boolean done = false;
				int score = 1;
				do {
					if (!(Arrays.equals(comp_pass, comp_decrypt))) {
						score--;
						if (score <=-2) {
							hint(comp_pass, comp_decrypt);
						}
						System.out.println(Arrays.toString(comp_decrypt));
						System.out.println("Take a guess as to what the password is!");
						String guess = user.next();
						char[] guessed = stringToArray(guess);
						for (int i = 0; i< Math.min(comp_pass.length, guessed.length); i++) {
							if (comp_pass[i]==guessed[i]&& comp_decrypt[i]=='_') {
								comp_decrypt[i] = comp_pass[i];
								score+=2;
							}
						}
					}
					else {
						System.out.println("Done!");
						System.out.println("Your score was: "+ score);
						done = true;
					}
				}while(!done);
			}
			System.out.println("Do you want to continue playing?");
			String choose = user.next();
			if (choose.toLowerCase().charAt(0)=='n') {
				play = false;
			}
		}while (play);
	
	}
	
	public static char[] create(String user, Random rand) throws FileNotFoundException{
		Scanner read = null;
		if (user.equals("easy")) {
			System.out.println("Hint: think about these sorts of passwords for their convienience, not their complexity!");
			read = new Scanner(new File("pass.txt"));
			
		}
		else if (user.equals("medium")) {
			read = new Scanner(new File("word.txt"));
		}
		String word = "";
		char[] a;
		if (user.equals("easy")||user.equals("medium")){
			ArrayList<String> words = new ArrayList<String>();
			while(read.hasNext()) {
				String thing = read.next();
				words.add(thing);
			}
			int index = rand.nextInt(words.size());
			for (int i = 0; i<index; i++) {
				word = words.get(i);
			}
			
		}
		else {
			char[] list = {
			               'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M',
			               'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z',
			               'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm',
			               'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z',
			               '0', '1', '2', '3', '4', '5', '6', '7', '8', '9',
			               '!',  '#', '$', '%', '&','*', '+', ',', '=', '?', '@', '^',};

			for (int i = 0; i<= rand.nextInt(list.length); i++) {
				word += list[rand.nextInt(list.length)];
			}
			
		}
		a = stringToArray(word);
		return a;
	}
	
	public static char[] stringToArray(String word) {
		char[] a = new char[word.length()];
		for (int i = 0; i<a.length; i++) {
			a[i] = word.charAt(i);
		}
		return a;
	}
	
	public static char[] decrypt(Random random, char[] a) {
		int how = a.length/2;
		ArrayList<Integer> list = new ArrayList<Integer>();
		for (int i = 0; i < a.length; i++) {
			list.add(i);
		}
		char[] b = new char[a.length];
		for (int i = 0; i < a.length; i++) {
			b[i] = '_';
		}
		for (int i = 0; i< how; i++) {
			int num = random.nextInt(list.size());
			int index = list.get(num);
			b[index] = a[index];
			list.remove(num);
		}
		return b;
	}
	
	public static void hint(char[] ans, char[] guess) {
		System.out.println("Here's a hint for you!");
		int c = 0;
		for (int i = 0; i< ans.length; i++) {
			if (c== 0 && guess[i] == '_') {
				c++;
				guess[i] = ans[i];
			}
		}
	}

}

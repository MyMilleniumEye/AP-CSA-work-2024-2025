/* Sameer Taticherla - Chapter 1 PP
 9/12/2024
 This project's function is to print out lines of a song */

public class Song {
	
	public static void verseOne() {
		// This first bit is to introduce the cat (as in the song we find him under a tree so on and so forth)
		System.out.println("Bought me a cat and the cat pleased me,");
		System.out.println("I fed my cat under yonder tree.");
		cat();
	}
	
	public static void cat() {
		//This line is repeated many times throughout the song, so it'd be better as a function
		System.out.println("Cat goes fiddle-i-fee.");
		System.out.println();
	}
	
	public static void verseTwo() {
		//This next bit intoduces the hen
		System.out.println("Bought me a hen and the hen pleased me,");
		System.out.println("I fed my hen under yonder tree.");
		hen();
		cat();
	}
	
	public static void hen() {
		//The hen's line is also repeated a lot, it should be a method too.
		System.out.println("Hen goes chimmy-chuck, chimmy-chuck,");
 
	}
	
	public static void verseThree() {
		// and now the duck
		System.out.println("Bought me a duck and the duck pleased me,");
		System.out.println("I fed my duck under yonder tree.");
		duck();
		hen();
		cat();
	}
	
	public static void duck() {
		// Duck's sounds are going to be a method too.
		System.out.println("Duck goes quack, quack,");
	}
	
	public static void verseFour() {
		// enter goose
		System.out.println("Bought me a goose and the goose pleased me,");
		System.out.println("I fed my goose under yonder tree.");
		goose();
		duck();
		hen();
		cat();
	}
	
	public static void goose() {
		//Goose's lines here
		System.out.println("Goose goes hissy, hissy,");
	}
	
	public static void verseFive() {
		// and then the sheep
		System.out.println("Bought me a sheep and the sheep pleased me,");
		System.out.println("I fed my sheep under yonder tree.");
		sheep();
		goose();
		duck();
		hen();
		cat();
	}
	
	public static void sheep() {
		// sheep sounds
		System.out.println("Sheep goes baa, baa,");
	}
	
	public static void finalVerse() {
		//I'm not going to create a seperate method for the pig, seeing as it only needs it once
		System.out.println("Bought me a pig and the pig pleased me,");
		System.out.println("I fed my pig under yonder tree.");
		System.out.println("Pig goes oink, oink,");
		sheep();
		goose();
		duck();
		hen();
		cat();
	}
	
	public static void main(String[] args) {
		// And now we are putting it all together
		verseOne();
		verseTwo();
		verseThree();
		verseFour();
		verseFive();
		finalVerse();
	}
	
}


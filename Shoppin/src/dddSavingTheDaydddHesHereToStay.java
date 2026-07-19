import java.util.*;
public class dddSavingTheDaydddHesHereToStay {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int d = 20;
		hola(d);
		System.out.println(d);
		Item a = new Item("silly putty", 3.95, 10, 19.99);
		ItemOrder i = new ItemOrder(a ,1);
		ItemOrder b = new ItemOrder(a ,1);
		System.out.println(i.equals(b));
		ShoppingCart m = new ShoppingCart();
		String c = "";
		c += 'a';
		c += 'b';
		System.out.println(c);
		
		
		
	}
	
	public static void hola (int a) {
		a-=10;
		System.out.println(a);
		a-=2;
		System.out.println(a);
	}

}

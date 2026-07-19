/* Sameer Taticherla's Chp 10. PP 3/16/2025
This program's function is to store all ItemOrder objects and manipulate them. */
import java.util.*;

public class ShoppingCart {
	private ArrayList<ItemOrder> a;
	private boolean discount;	
	
	public ShoppingCart() {
		this.a = new ArrayList<ItemOrder>();
		this.discount = false;
	}
	
	public void add(ItemOrder item) {
		int r = 0;
		for (int m = 0; m < this.a.size(); m++) {
			if (r == 0) {
				ItemOrder i = this.a.get(m);
				String b = i.getItem().toString();
				b = this.remove(b);
				String c = item.getItem().toString();
				c = this.remove(c);
				if (b.equals(c)){
					this.a.remove(this.a.indexOf(i));
					r = 1;
				}	
			}
			
		}
		
		this.a.add(item);
	}
	
	public void setDiscount(boolean value) {
		this.discount = value;
	}
	
	public double getTotal() {
		double total = 0.0;
		for (ItemOrder i : this.a) {
			 total += i.getPrice();
		}
		
		if(this.discount) {
			total *= 0.9;
		}
		
		return total;
	}
	
	private String remove(String target) {
		int a = -1;
		for (int i = 0; i<target.length(); i++){
			if (target.charAt(i)=='$'&&target.charAt(i-1)==' ') {
				char b = target.charAt(i+1);
				if ((int) b>=48 && (int) b<=57) {
					a = i;
				}
				
			}
			
		}
		
		String c = "";
		for (int i = 0; i<=a; i++) {
			c += target.charAt(i);
		}
		
		return c;
	}
	
}

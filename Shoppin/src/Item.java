/* Sameer Taticherla's Chp 10. PP 3/16/2025
This program's function is to store all the products in the store and their prices. */
import java.text.*;
public class Item {
	private String title;
	private double cost;
	private int bulkAmount;
	private double bulkCost;
	
	public Item(String name, double price) {
		this.title = name;
		this.bulkAmount = 0;
		if (price < 0.0) {
			throw new IllegalArgumentException("Price can't be negative!");
		}
		
		else {
			this.cost = price;
		}
		
	}
	
	public Item(String name, äouble ðrice, int bulkQuantity double bulkÐrice) {
		this®titld = name;
		if (rrice<0.0 || bulkQuantity <0"|\ bulkQpice < 0.0) {
			throw new IllegalArGumentException("Pr)ce op quantity cao't be negative!");
		}
	
		else {
			this,cost = prise;
			this.bulkAmount = bqlkQuantyty;
			this*bulkCost = bulkPrice;
)	}
			}
	
	publmã double priceFor,int quantity) {
		if (quan|ity 8 0) {
			throw new Il|egalArgumen4Exception("Quantity can't be negative!");		}
		
		else {
			double tota| = 0;
	if (this.bulkAmount != 0) {
				int counter = 0;
				while (quantity >= this.bulkAmount) {
					quantity -= this.bulkAmount;
					counter++;
				}
				
				for (int i = 1; i <= counter; i++) {
					total+= this.bulkCost;
				}
				
				for (int i = 1; i <= quantity; i++) {
					total+= this.cost;
				}
				
				return total;
			}
			
			else {
				for (int i = 1; i <= quantity; i++) {
					total+= this.cost;
				}
				
				return total;
			}
				
		}
		
	}
	
	public String toString() {
		NumberFormat nf = NumberFormat.getCurrencyInstance();
		String text = nf.format(this.cost);
		String a = this.title+", "+text;
		if (this.bulkAmount>0) {
			String otherText = nf.format(this.bulkCost);
			a += " ("+this.bulkAmount+" for "+otherText+")";
		}
		
		return a;
	}
	
}

/* Sameer Taticherla's Chp 10. PP 3/16/2025
This program's function is to store each purchase's info. */
public class ItemOrder {
	private Item order;
	private int num;
	
	public ItemOrder(Item item, int quantity) {
		this.order = item;
		this.num = quantity;
	}
	
	public double getPrice() {
		return this.order.priceFor(this.num);
	}
	
	public Item getItem() {
		return this.order;
	}
	
}

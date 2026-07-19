/* Sameer Taticherla's Chp 10. PP 3/16/2025
This program's function is to create a catalogue which stores information about how the items are collected. */
import java.util.*;

public class Catalog {
	private String title;
	private ArrayList<Item> array;
	
	public Catalog(String name) {
		this.title = name;
		this.array = new ArrayList<Item>();
	}
	
	public void add(Item item) {
		this.array.add(item);
	}
	
	public int size() {
		return array.size();
	}
	
	public Item get(int i) {
		return array.get(i);
	}
	
	public String getName() {
		return this.title;
	}
}

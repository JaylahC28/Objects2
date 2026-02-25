package CakeShop;

import java.util.ArrayList;
import java.util.Collections;

public class Inventory {
	private final ArrayList<Cake> cakes;

	public Inventory(){
		cakes = new ArrayList<>();
	}

	// TODO - make an addCake function that adds a cake to the cakes list
	public void addCake(Cake cake){
		cakes.add(cake);

	}

	// TODO - print the inventory, i.e. cakes, using the printCard method
	// of each cake.
	// Make sure to sort the cakes list before printing
	public void listInventory(){
		Collections.sort(cakes);
		for (Cake c : cakes) {
			c.printCard();
		}
	}


}

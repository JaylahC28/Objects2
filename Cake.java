package CakeShop;

public class Cake implements Comparable<Cake>{
	// Instance variables
	private final int tiers;
	private final String flavor;
	private double price;

	// TODO - Make a constructor for the class that takes in and sets tiers, flavor, and price
    public Cake(int tiers, String flavor, double price) {
        this.tiers = tiers;
		this.flavor = flavor;		
        this.price = price;
    }

	public int getTiers(){
		return tiers;
	}

	public String getFlavor(){
		return flavor;
	}

	public double getPrice(){
		return price;
	}

	// TODO - Make 3 getter functions that return the value
	// of the data members of this class
	// call them "getTiers", "getFlavor", and "getPrice"


	// setter functions
	// With our new constructor, only the price should be able to change in the future
	public void setPrice(double p){
		price = p;
	}

	public void printCard(){
		System.out.printf("A %d tier %s cake \t\t $%.2f\n", tiers, flavor, price);
	}

	// TODO - implement the compareTo function for the following comparisions:
	// First, flavors alphabetically
	// Second(if flavors are the same), price in ascending order
	@Override
	public int compareTo(Cake c) {
        int flavorCompare = this.flavor.compareTo(c.flavor);

		if(flavorCompare != 0){
			return flavorCompare;
		}
		return Double.compare(this.price, c.price);         
	}

}

package Collection;

public class Laptop implements Comparable<Laptop> {
	private String name;
	private Double price;
	private String model;
	private String brand;

	public Laptop(String name, Double price, String model, String brand) {
		this.name = name;
		this.brand = brand;
		this.price = price;
		this.model = model;

	}

	@Override
	public String toString() {
		return "Name: " + name + ", Price: " + price + ", Model: " + model + ", Brand: " + brand;
	}

	@Override
	public int compareTo(Laptop o) {
//		if (this.price < o.price) {
//			return -1;
//		} else if (this.price > o.price) {
//			return 1;
//		} else {
//			return 0;
//		}
return this.name.compareTo(o.name);
	}

}

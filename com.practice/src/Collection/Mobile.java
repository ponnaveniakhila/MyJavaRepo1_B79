package Collection;

public class Mobile {
	private String name;
	private Double price;
	private String model;
	private String brand;
	public Mobile(String name, Double price, String model, String brand) {
	
		this.name = name;
		this.price = price;
		this.model = model;
		this.brand = brand;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Double getPrice() {
		return price;
	}
	public void setPrice(Double price) {
		this.price = price;
	}
	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	@Override
	public String toString() {
		return "Mobile [name=" + name + ", price=" + price + ", model=" + model + ", brand=" + brand + "]";
	}
	
}

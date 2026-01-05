
public class Grocery {
	
	private String name ;
	private int quantity;
	private Double price;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public Double getPrice() {
		return price;
	}
	public void setPrice(Double price) {
		this.price = price;
	}
	@Override
	public String toString() {
		return "Grocery [name=" + name + ", quantity=" + quantity + ", price=" + price + "]";
	}
	public Grocery(String name, int quantity, Double price) {
		super();
		this.name = name;
		this.quantity = quantity;
		this.price = price;
	}
	
	
}

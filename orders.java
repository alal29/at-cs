import java.util.*;

public class orders {

	private String companyName;
	private Map<String, Integer> products;
	private Date orderDate;
	private String store;
	

	public orders() {
		products = new TreeMap<>();
		companyName = "";
		products.put("burgers", 0);
		products.put("buns", 0);
		products.put("straws", 0);
		products.put("fries", 0);
		products.put("cokesyrup", 0);
		products.put("cups", 0);
		products.put("napkins", 0);
		orderDate = new Date();
	}

	public orders(String or) {
		products = new TreeMap<>();
		String[] ord = or.split(" ");
		products.put("burgers", 0);
		products.put("buns", 0);
		products.put("straws", 0);
		products.put("fries", 0);
		products.put("cokesyrup", 0);
		products.put("cups", 0);
		products.put("napkins", 0);
		companyName = or.substring(0, or.indexOf(" "));
		store= or.substring(0, or.indexOf("#"));
		
		//01-01-2010 McDonalds#19 burgers-1 buns-2 cups-5 straws-4
		for (String x : ord) {
			for (String product : products.keySet()) {
				if (x.contains(product)) {
					products.put(product, products.get(product) + Integer.parseInt(x.substring(x.indexOf("-")+1)));
				}
			}
		}
		
		orderDate = new Date();
	}
	

	public String getCompanyName() {
		return companyName;
	}
	
	

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public Map<String, Integer> getProducts() {
		return products;
	}

	public void setProducts(Map<String, Integer> products) {
		this.products = products;
	}
	
	public Date getOrderDate() {
        return orderDate;
    }
	
	public String toString() {
		String output = this.getCompanyName()  +": ";
		for (String x : products.keySet()) {
			output += x + "-" + products.get(x) + " ";
		}
		return output;
	}

	public String getStore() {
		return store;
	}

	public String getTotItems() {
		int total = 0;
		for (Integer v : products.values()) {
			if (v != null) total += v;
		}
		return Integer.toString(total);
	}

}
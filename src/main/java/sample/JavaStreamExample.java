package sample;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

class Product{  
    int id;  
    String name;  
    float price;  
    public Product(int id, String name, float price) {  
        this.id = id;  
        this.name = name;  
        this.price = price;  
    }
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public float getPrice() {
		return price;
	}
	public void setPrice(float price) {
		this.price = price;
	}  
}  

class Company implements Comparable<Company>{
	String name;
	int rating;
	public Company(String name, int rating) {
		super();
		this.name = name;
		this.rating = rating;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getRating() {
		return rating;
	}
	public void setRating(int rating) {
		this.rating = rating;
	}
	@Override
	public int compareTo(Company o) {
		if(this.name.compareTo(o.name) == 0) {
			return this.rating - o.rating;
		}
		return this.name.compareTo(o.name);
	}
}

public class JavaStreamExample {  
    public static void main(String[] args) {  
        List<Product> productsList = new ArrayList<Product>();  
        //Adding Products  
        productsList.add(new Product(1,"HP Laptop",25000f));  
        productsList.add(new Product(2,"Dell Laptop",30000f));  
        productsList.add(new Product(3,"Lenevo Laptop",28000f));  
        productsList.add(new Product(4,"Sony Laptop",28000f));  
        productsList.add(new Product(5,"Apple Laptop",90000f));  
        List<Float> productPriceList = new ArrayList<Float>();  
        for(Product product: productsList){  
              
            // filtering data of list  
            if(product.price<30000){  
                productPriceList.add(product.price);    // adding price to a productPriceList  
            }  
        }
        
        Map<Integer, String> map = productsList.stream()
        		.collect(Collectors.toMap(Product::getId, Product::getName));
        System.out.println(map);
        
//        List<Float> productPriceList2 =productsList.stream()  
//                .filter(p -> p.price > 30000)// filtering data  
//                .map(p->p.price)        // fetching price  
//                .collect(Collectors.toList()); // collecting as list  
//        System.out.println(productPriceList2);   // displaying data  
//        
//        Float totalPrice = productsList.stream()
//        		.map(p -> p.price)
//        		.reduce(0.0f,(sum,price) -> sum+price);
//        System.out.println(totalPrice);
        List<Company> companies = new ArrayList<>();

        // Adding dummy data
        companies.add(new Company("ABC Corp", 4));
        companies.add(new Company("XYZ Inc", 3));
        companies.add(new Company("LMN Enterprises", 5));
        companies.add(new Company("ABC Corp", 3)); // Adding a duplicate name for testing compareTo method
        companies.add(new Company("EFG Ltd", 4));
        
        // Sorting the list of companies
        Collections.sort(companies);

        // Printing the sorted list
        for (Company company : companies) {
            System.out.println("Name: " + company.getName() + ", Rating: " + company.getRating());
        }
    }  
}  
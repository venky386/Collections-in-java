package com.venky.vector;

import java.util.Collections;
import java.util.Vector;

record Product(Integer id, String name, Double price) implements Comparable<Product>
{
	@Override
	public int compareTo(Product p) {
		
		return Integer.compare(this.id, p.id);
	}
}

public class VectorDemo2 
{
	public static void main(String[] args) 
	{
		Vector<Product> listOfProduct = new Vector<>();
		
		listOfProduct.add(new Product(111, "Laptop", 5000D));
		listOfProduct.add(new Product(222, "Hardisk", 4000D));
		listOfProduct.add(new Product(333, "Mobile", 45000D));
		listOfProduct.add(new Product(444, "Watch", 3000D));
		
		IO.println("Original Data");
		
		for(Product prod : listOfProduct)
		{
			IO.println(prod);
		}
		Collections.sort(listOfProduct);
		IO.println("After sorting based on the ID");
		
		for(Product prod : listOfProduct)
		{
			IO.println(prod);
		}
	}

}

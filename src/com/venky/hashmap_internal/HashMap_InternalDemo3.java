package com.venky.hashmap_internal;

import java.util.HashMap;

record Product(Integer id, String name)
{
	
}

public class HashMap_InternalDemo3 
{
	public static void main(String[] args)
	{
		Product p1 = new Product(1, "Laptop");
		Product p2 = new Product(1, "Laptop");
		
		HashMap<Product,String> map = new HashMap<>();
		
		map.put(p1 ,"Hyd");
		map.put(p2 ,"Pune");
		
		IO.println("Size : "+map.size());
		IO.println(map);
	}

}

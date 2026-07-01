package com.venky.hashmap_internal;

import java.util.HashMap;
import java.util.Objects;

class Customer
{
	private int id;
	private String name;
	
	
	public Customer(int id, String name) 
	{
		super();
		this.id = id;
		this.name = name;
	}
	
	@Override
	public String toString() {
		return "Customer [id=" + id + ", name=" + name + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, name);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Customer other = (Customer) obj;
		return id == other.id && Objects.equals(name, other.name);
	}	
	
}
public class HashMap_InternalDemo2 
{
   public static void main(String[] args)
   {
	   Customer c1 = new Customer(1, "Venkatesh");
	   Customer c2 = new Customer(2, "Xerox");
	   
	   HashMap<Customer,String> map = new HashMap<>();
	   
	   map.put(c1, "Bangalore");
	   map.put(c2, "Hyderabad");
	   
	   IO.println(map);
	   IO.println("size : "+map.size());
   }
}

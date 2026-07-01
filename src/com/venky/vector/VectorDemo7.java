package com.venky.vector;

import java.util.Vector;

record Customer(Integer id, String name, Double bill)
{
	
}

public class VectorDemo7 
{
	public static void main(String[] args) 
	{
      Customer c1 = new Customer(101, "venky", 120000D);
      Customer c2 = new Customer(102, "rajesh", 100000D);
      Customer c3 = new Customer(103, "ramu", 39000D);
      Customer c4 = new Customer(104, "adarsh", 65000D);
      Customer c5 = new Customer(105, "simha", 90000D);
      
      Vector<Customer> listOfCustomers = new Vector<>();
      
      listOfCustomers.add(c1);
      listOfCustomers.add(c2);
      listOfCustomers.add(c3);
      listOfCustomers.add(c4);
      listOfCustomers.add(c5);
	
	  IO.println("original data");
	  for(Customer cust : listOfCustomers)
	  {
		  IO.println(cust);
	  }
	
	  
	  IO.println("Retrive only those customer who bill is > 100000");
	  
	  listOfCustomers
	          .stream()
	              .filter(cust -> cust.bill()>100000)
	                  .forEach(customer -> IO.println(customer.name()));
		}
}

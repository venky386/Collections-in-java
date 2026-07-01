package com.venky.vector;

import java.util.Vector;

record Employee(Integer id, String name, Double price)
{
	
}

public class VectorDemo5
{
	public static void main(String[] args) 
	{
		Vector<Employee> listOfEmployee = new Vector<>();
		
		listOfEmployee.add(new Employee(111, "Laptop", 5000D));
		listOfEmployee.add(new Employee(222, "Hardisk", 4000D));
		listOfEmployee.add(new Employee(333, "Mobile", 45000D));
		listOfEmployee.add(new Employee(444, "Watch", 3000D));
		
		IO.println("Original Data");
		
		for(Employee emp : listOfEmployee)
		{
			IO.println(emp);
		}
		
		Integer id = Integer.parseInt(IO.readln("Enter the employee id you want to delete : "));
		
		for(Employee emp : listOfEmployee)
		{
			if(emp.id().equals(id))
			{
				listOfEmployee.remove(emp);
				break;
			}
		}
		IO.println("After deleting the data ");
		for(Employee emp : listOfEmployee)
		{
			IO.println(emp);
		}
		
	}
}
package com.venky.arraylist2;

import java.util.ArrayList;

public class Directory 
{
  private ArrayList<Employee> employees;

  public Directory()
  {
	this.employees = new ArrayList<>();
  }
  
  public void addEmployee(Employee emp)
  {
	  employees.add(emp);
  }
  
  public void displayEmployee()
  {
	  for(Employee emp1 : employees)
	  {
		  IO.println(emp1);
	  }
	  
	  if(employees.isEmpty())
	  {
		  IO.println("Employee List is empty.");
	  }
  }
  
  public void updateEmployee(int index,Employee emp2)
  {
	  if(index<=0 && index<employees.size())
	  {
		  employees.set(index, emp2);
	  }
	  else
	  {
	  IO.println("Invalid index");
	  }
  }
  
  public void deleteEmployee(int index)
  {
	  if(index<=0 && index<employees.size())
	  {
		  employees.remove(index);
	  }
	  else
	  {
	  IO.println("Invalid index");
	  }
  }
  
  
}

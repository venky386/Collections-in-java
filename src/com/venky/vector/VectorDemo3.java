package com.venky.vector;

import java.util.Vector;

public class VectorDemo3 
{
	public static void main(String[] args) 
	{
		Vector<Integer> listOfNumber = new Vector<>();
		
		for(int i=0;i<100;i++)
		{
			listOfNumber.add(i);
		}		
		IO.println("Capacity is : "+listOfNumber.capacity());
		IO.println("Size is : "+listOfNumber.size());
		
		listOfNumber.add(999);
		
		IO.println("Capacity is : "+listOfNumber.capacity());
		IO.println("Size is : "+listOfNumber.size());
			
	}
}

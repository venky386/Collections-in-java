package com.venky.vector;

import java.util.Arrays;
import java.util.Collections;
import java.util.Vector;

public class VectorDemo4 
{
	public static void main(String[] args) 
	{
		Vector<Integer> listOfNumber = new Vector<>();
		
		listOfNumber.add(67);
		listOfNumber.add(50);
		listOfNumber.add(99);
		listOfNumber.add(77);
		listOfNumber.add(12);
		listOfNumber.forEach(IO::println);
		
		IO.println("==========================");
		listOfNumber.sort(Integer::compareTo);
		
		IO.println("After sorting");
		listOfNumber.forEach(IO::println);
		
		IO.println("==========================");
		IO.println("Maximum element : "+Collections.max(listOfNumber));
		IO.println("Minimum element : "+Collections.min(listOfNumber));
		
		IO.println("==========================");
		IO.println("Reverse Order");
		Collections.reverse(listOfNumber);
		listOfNumber.forEach(IO::println);

		IO.println("==========================");
		Object[] array = listOfNumber.toArray();
		
		IO.println(Arrays.toString(array));
	}
}

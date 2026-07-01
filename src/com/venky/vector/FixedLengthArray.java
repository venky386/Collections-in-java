package com.venky.vector;

import java.util.Arrays;
import java.util.List;

public class FixedLengthArray 
{
	public static void main(String[] args) 
	{
        List<Integer>listOfNumbers = Arrays.asList(1,2,3,4,5,6,7,8,9);
        listOfNumbers.set(0, 100);
        listOfNumbers.set(2, 200);
        listOfNumbers.set(4, 300);
        listOfNumbers.set(6, 400);
        
        listOfNumbers.forEach(IO::println);	
	}

}

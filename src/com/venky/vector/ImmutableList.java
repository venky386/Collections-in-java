package com.venky.vector;

import java.util.List;

public class ImmutableList 
{
	public static void main(String[] args) 
	{
        List<Integer> listOfNumbers = List.of(1,2,3,4,5,6,7,8,9);
        listOfNumbers.set(0, 100);
        
        listOfNumbers.forEach(IO::println);//java.lang.UnsupportedOperationException
	}

}

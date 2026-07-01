package com.venky.stack;

import java.util.Stack;

public class StackDemo1 
{
	public static void main(String[] args) 
	{
		Stack<String> cities = new Stack<>();
		
		cities.push("Hyderabad");
		cities.push("Bangalore");
		cities.push("Vizag");
		
		IO.println(cities);
		
		IO.println(cities.search("Goa"));
		IO.println(cities.search("vizag"));
		
	}
}

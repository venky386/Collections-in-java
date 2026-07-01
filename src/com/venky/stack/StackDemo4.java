package com.venky.stack;

import java.util.Stack;

public class StackDemo4 
{
	public static void main(String[] args) 
	{
		Stack<String> stk = new Stack<>();
		stk.add("Apples");
		stk.add("Mangoes");
		stk.add("Grapes");
		stk.add("Orange");
		
		IO.println("Stack : "+stk);
		
		String fruits = stk.peek();
		
		IO.println("Element at top :"+fruits);
		IO.println("Stack Elements are : "+stk);
		
	}

}

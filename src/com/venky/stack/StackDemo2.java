package com.venky.stack;

import java.util.EmptyStackException;
import java.util.Stack;

public class StackDemo2 
{
	public static void main(String[] args) 
	{
        Stack<Integer> s = new Stack<>();
        
        try {
        	s.push(12);
        	s.push(20);
        	s.push(36);
        	s.push(10);
        	s.push(10);
        	
        	IO.println("Aftrer insertion elements are : "+s);
        	
        	IO.println("Fetching the elements using pop method");
        	
        	IO.println(s.pop());
        	IO.println(s.pop());
        	IO.println(s.pop());
        	IO.println(s.pop());
        	IO.println(s.pop());
        	
        	IO.println("Aftrer deletion elements are : "+s);
        	
        }
        catch(EmptyStackException e)
        {
        	e.printStackTrace();
        }
	}

}

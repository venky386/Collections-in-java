package com.venky.stack;

import java.util.Stack;

public class StackDemo3 
{
	public static void main(String[] args) 
	{
        Stack<Integer> s1 = new Stack<>();
        s1.add(10);
        s1.add(10);
        s1.add(10);
        
        s1.forEach(x -> IO.println(x));
    
        Stack<String> s2 = new Stack<>();
        IO.println("===========");
        
        s2.add("Java");
        s2.add("is");
        s2.add("programming");
        s2.add("language");
        
        s2.forEach(x -> IO.println(x));
        
	}

}

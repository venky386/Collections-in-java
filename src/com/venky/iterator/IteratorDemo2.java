package com.venky.iterator;

import java.util.Iterator;
import java.util.Vector;

public class IteratorDemo2 
{
	public static void main(String[] args)
	{
		Vector<Integer> v1 = new Vector<>();
	    
	    v1.add(10);
	    v1.add(20);
	    v1.add(30);
	    v1.add(40);
	    
	    Iterator<Integer> itr = v1.iterator();
	    while(itr.hasNext())
	    {
	      IO.println(itr.next());	
	    }
	}

}

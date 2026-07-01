package com.venky.listiterator;

import java.util.ListIterator;
import java.util.Vector;

public class ListIteratorDemo2 
{
	public static void main(String[] args) 
	{
     Vector<String> v1 = new Vector<>();
	    
	    v1.add("hyd");
	    v1.add("pune");
	    v1.add("goa");
	    v1.add("vizag");
	    
	    ListIterator<String> litr = v1.listIterator();
	    while(litr.hasNext())
	    {
	    	IO.println(litr.next().toUpperCase());
	    }
	    IO.println("======");
	    while(litr.hasPrevious())
	    {
	    	IO.println(litr.previous().toUpperCase());
	    }

	}

}

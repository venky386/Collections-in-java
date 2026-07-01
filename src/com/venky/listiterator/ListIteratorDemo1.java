package com.venky.listiterator;

import java.util.ListIterator;
import java.util.Vector;

public class ListIteratorDemo1 
{
	public static void main(String[] args) 
	{
      Vector<Integer> v1 = new Vector<>();
	    
	    v1.add(10);
	    v1.add(20);
	    v1.add(30);
	    v1.add(40);
	    
	    ListIterator<Integer> litr = v1.listIterator();
	    while(litr.hasNext())
	    {
	    	IO.println(litr.next());
	    }
	    IO.println("======");
	    while(litr.hasPrevious())
	    {
	    	IO.println(litr.previous());
	    }

	}

}

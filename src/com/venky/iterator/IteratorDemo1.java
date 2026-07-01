package com.venky.iterator;

import java.util.Collections;
import java.util.Iterator;
import java.util.Vector;

public class IteratorDemo1 
{
	public static void main(String[] args)
	{
	    Vector<String> v1 = new Vector<>();
	    
	    v1.add("hyd");
	    v1.add("pune");
	    v1.add("goa");
	    v1.add("vizag");
	    		
	    		
	    Collections.sort(v1);
	    Iterator<String> itr = v1.iterator();
	    while(itr.hasNext())
	    {
	    	IO.println(itr.next());
	    }
	}

}

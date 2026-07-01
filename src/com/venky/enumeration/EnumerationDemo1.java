package com.venky.enumeration;

import java.util.Enumeration;
import java.util.Vector;

public class EnumerationDemo1 
{
	public static void main(String[] args) 
	{
        Vector<String> v1 = new Vector<>();
	    
	    v1.add("hyd");
	    v1.add("pune");
	    v1.add("goa");
	    v1.add("vizag");
	    
	    
	    Enumeration<String> ele = v1.elements();
	    while(ele.hasMoreElements())
	    {
	    	IO.println(ele.nextElement());
	    }
	}

}

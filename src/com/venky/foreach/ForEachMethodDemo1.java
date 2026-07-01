package com.venky.foreach;

import java.util.Vector;
import java.util.function.Consumer;

public class ForEachMethodDemo1
{
	public static void main(String[] args)
	{
        Vector<String> v1 = new Vector<>();
	    
	    v1.add("hyd");
	    v1.add("pune");
	    v1.add("goa");
	    v1.add("vizag");
	    
	    // using Inner class
	    Consumer<String> con = new Consumer<String>() 
	    {

			@Override
			public void accept(String city) 
			{
			  IO.println(city.toUpperCase());
			}
	    	
		};
		
		v1.forEach(con);
		
		IO.println("======");
		
		//using lambda
		
		Consumer<String> c1 = city -> IO.println(city);
		v1.forEach(c1);
		
		IO.println("======");
		
		//Using lambda to forEach()
		
		v1.forEach(city -> IO.println(city));
	}

}

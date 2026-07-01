package com.venky.hashmap_internal;

import java.util.HashMap;

public class HashMap_InternalDemo1 
{
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static void main(String[] args) 
	{
		HashMap<Integer,String> hm1 = new HashMap();
		
		hm1.put(1, "Venky");
		hm1.put(2, "Vedhansh");
		hm1.put(3,(new String("Pranitha")));		
		IO.println("Size is : "+hm1.size());
		IO.println(hm1);		
		IO.println("======================");
		
		
		HashMap<Integer,Integer> hm2 = new HashMap();
		
		hm2.put(1, 128);
		hm2.put(2, 128);
		IO.println("Size is : "+hm2.size());
		IO.println(hm2);		
		IO.println("======================");
		
        HashMap<Object,Object> hm3 = new HashMap();
		
		hm3.put("A", 93927);
		hm3.put("B", 25128);		
		IO.println("Size is : "+hm3.size());
		IO.println(hm3);		
		
	}

}

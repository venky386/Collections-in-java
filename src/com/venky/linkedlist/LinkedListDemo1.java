package com.venky.linkedlist;

import java.util.ArrayList;
import java.util.LinkedList;

public class LinkedListDemo1 
{
	public static void main(String[] args) 
	{
       final int ITERATION = 100000;
       
       ArrayList<Integer> arrayList = new ArrayList<Integer>();
       
       long startTime = System.currentTimeMillis();
       
       for(int i=0;i<ITERATION;i++)
       {
    	   arrayList.add(0,i);
       }
       
       long endTime = System.currentTimeMillis();
       
       IO.println("Total time taken by arrayList class : "+(endTime - startTime)+"ms");
       
       LinkedList<Integer> linkedList = new LinkedList<Integer>();
       
       startTime = System.currentTimeMillis();
       
       for(int i=0;i<ITERATION;i++)
       {
    	   arrayList.add(0,i);
       }
       
       endTime = System.currentTimeMillis();
       
       IO.println("Total time taken by linkedList class : "+(endTime - startTime)+"ms");
	}

}

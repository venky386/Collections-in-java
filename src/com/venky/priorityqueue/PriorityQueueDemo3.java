package com.venky.priorityqueue;

import java.util.Collections;
import java.util.PriorityQueue;

public class PriorityQueueDemo3 
{

	public static void main(String[] args) 
	{
		PriorityQueue<Integer> pq1 = new PriorityQueue<>(Collections.reverseOrder());
	       
	       pq1.add(1);
	       pq1.add(2);
	       pq1.add(3);
	       pq1.add(4);
	       
	       while(!pq1.isEmpty())
	       {
	    	   IO.println(pq1.poll());
	       }

	}

}

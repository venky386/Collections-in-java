package com.venky.priorityqueue;

import java.util.PriorityQueue;

public class PriorityQueueDemo2 
{
	public static void main(String[] args) 
	{
		PriorityQueue<Integer> pq = new PriorityQueue<>();
	       
	       pq.add(4);
	       pq.add(3);
	       pq.add(2);
	       pq.add(1);
	       
	       IO.println(pq);
	       
	}

}

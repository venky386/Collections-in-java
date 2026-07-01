package com.venky.priorityqueue;

import java.util.PriorityQueue;

public class PriorityQueuedemo1 
{
	public static void main(String[] args) 
	{
       PriorityQueue<Object> pq = new PriorityQueue<>();
       
       pq.add("C");
       pq.add("D");
       pq.add("B");
       pq.add("A");
       
       IO.println(pq);
	}

}

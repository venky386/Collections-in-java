package com.venky.priorityqueue;

import java.util.PriorityQueue;

public class PriorityQueueDemo5 
{
	public static void main(String[] args) 
	{
         PriorityQueue<Integer> pq = new PriorityQueue<>();
         
         int choice; 
         do
         {
        	 IO.println("==== PriorityQueue Menu ====");
        	 IO.println("1. Insert Element");
        	 IO.println("2. Remove head element");
        	 IO.println("3. View head element");
        	 IO.println("4. Display PriorityQueue");
        	 IO.println("5. Exit");
        	 
        	 choice = Integer.parseInt(IO.readln("Enter your choice : "));
        	 
        	 switch(choice)
        	 {
        	 case 1: 
        	       int val = Integer.parseInt(IO.readln("Enter element to insert : "));
        	       pq.add(val);
        	       IO.println(val+" Inserted");
        	       break;
        	       
        	 case 2:
        		   if(pq.isEmpty())
        		   {
        			   IO.println("PriorityQueue is empty");
        		   }
        		   else
        		   {
        			   IO.println("Removed : "+pq.poll());
        		   }
        		   break;
        		   
        	 case 3:
        		  if(pq.isEmpty())
      		      {
      			   IO.println("PriorityQueue is empty");
      		      }
      		      else
      		      {
      			   IO.println("Head element : "+pq.peek());
      		      }
      		      break;
      		   
        	 case 4:
        		  IO.println("PriorityQueue : "+pq);
        		  break;
        		  
        	 case 5:
        		  IO.println("Exiting...");
        		  break;
        		  
        	 default : IO.println("Invalid Choice : ");
        	 }
         }while(choice!=5);

	}

}

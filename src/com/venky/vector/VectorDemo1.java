package com.venky.vector;

import java.util.Collections;
import java.util.Vector;

public class VectorDemo1 
{
	public static void main(String[] args) 
	{
       Vector<Integer> listOfNumber = new Vector<>();
       
       listOfNumber.add(100);
       listOfNumber.add(200);
       listOfNumber.add(300);
       listOfNumber.add(400);
       listOfNumber.add(500);
       
       for(int i=0;i<listOfNumber.size();i++)
       {
    	   IO.println(listOfNumber.get(i));
       }
       IO.println("=================");
       
       Collections.sort(listOfNumber);
       IO.println(listOfNumber);
       int sum1 = 0;
       
       for(int number : listOfNumber)
       {
     	   sum1 = sum1 + number;
       }
       IO.println("=====");
       IO.println("Sum is : "+sum1);
       
       IO.println("=====");
       listOfNumber.set(0, 1000);
       
       Collections.reverse(listOfNumber);
       IO.println(listOfNumber);
       
       IO.println("=====");
       
       int sum = 0;
             
       for(int number : listOfNumber)
       {
    	   sum = sum + number;
       }
       
       IO.println("Sum is : "+sum);
       
       IO.println("=========");
       
	}
}

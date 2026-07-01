package com.venky.linkedlist;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class LinkedListDemo2 
{
	public static void main(String[] args) 
	{
        LinkedList<Integer> link = new LinkedList<Integer>();
        link.add(100);
        link.add(200);
        link.add(300);
        link.add(400);
        
        IO.println(link.get(2));
        
        LinkedList<String> link2 = new LinkedList<String>();
        
        link2.addFirst("venkatesh");
        link2.add("Muchumarry");
        link2.addLast("Revanth");
        
        IO.println(link2.getFirst());
        IO.println(link2.getLast());
        
        link2.remove(1);
        
        IO.println(link2);
        
        List<String> listOfName = Arrays.asList("Venky","Revanth","Rohit","Dhoni","Kohli");
        listOfName.replaceAll(name -> name.toUpperCase());
        
        listOfName.forEach(IO::println);
        
//        IO.println(listOfName);
	}

}

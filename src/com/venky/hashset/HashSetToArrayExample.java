package com.venky.hashset;

import java.util.HashSet;

public class HashSetToArrayExample
{
    public static void main(String[] args)
    {
        HashSet<String> set = new HashSet<>();

        System.out.print("Enter number of elements: ");
        int n = Integer.parseInt(IO.readln());

        for(int i = 0; i < n; i++)
        {
            String element = IO.readln();
            set.add(element);
        }

        String[] arr = set.toArray(new String[0]);

        System.out.println("Array Elements:");

        for(String s : arr)
        {
            System.out.println(s);
        }
    }
}
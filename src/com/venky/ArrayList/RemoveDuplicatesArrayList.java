package com.venky.ArrayList;

import java.util.ArrayList;

public class RemoveDuplicatesArrayList
{
    public static void main(String[] args)
    {
        int n = Integer.parseInt(IO.readln());

        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<Integer> result = new ArrayList<>();

        for(int i = 0; i < n; i++)
        {
            int num = Integer.parseInt(IO.readln());
            list.add(num);
        }

        System.out.println("Original ArrayList: " + list);

        for(Integer num : list)
        {
            if(!result.contains(num))
            {
                result.add(num);
            }
        }

        System.out.println("ArrayList after removing duplicates: " + result);
    }
}
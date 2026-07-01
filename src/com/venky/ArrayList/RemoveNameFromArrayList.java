package com.venky.ArrayList;

import java.util.ArrayList;

public class RemoveNameFromArrayList
{
    public static void main(String[] args)
    {

        ArrayList<String> list = new ArrayList<>();

        int n = Integer.parseInt(IO.readln());

        for(int i = 0; i < n; i++)
        {
            String name = IO.readln();
            list.add(name);
        }

        System.out.println("ArrayList before removing: " + list);

        String removeName = IO.readln();

        list.removeIf(name -> name.equals(removeName));

        System.out.println("ArrayList after removing: " + list);
    }
}
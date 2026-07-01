package com.venky.ArrayList;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class Customer1
{
    private Integer customerNumber;
    private String customerName;
    private Double customerBill;

    public Customer1(Integer customerNumber, String customerName, Double customerBill)
    {
        this.customerNumber = customerNumber;
        this.customerName = customerName;
        this.customerBill = customerBill;
    }

    public Integer getCustomerNumber()
    {
        return customerNumber;
    }

    public String getCustomerName()
    {
        return customerName;
    }

    public Double getCustomerBill()
    {
        return customerBill;
    }

    public String toString()
    {
        return customerNumber + "  " + customerName + "  " + customerBill;
    }
}
class SortByNumber implements Comparator<Customer1>
{
    public int compare(Customer1 c1, Customer1 c2)
    {
        return c1.getCustomerNumber().compareTo(c2.getCustomerNumber());
    }
}
class SortByName implements Comparator<Customer1>
{
    public int compare(Customer1 c1, Customer1 c2)
    {
        return c1.getCustomerName().compareTo(c2.getCustomerName());
    }
}
class SortByBill implements Comparator<Customer1>
{
    public int compare(Customer1 c1, Customer1 c2)
    {
        return c1.getCustomerBill().compareTo(c2.getCustomerBill());
    }
}
public class Main
{
    public static void main(String[] args)
    {
        ArrayList<Customer1> list = new ArrayList<>();

        list.add(new Customer1(103,"Ravi",4500.50));
        list.add(new Customer1(101,"Venky",6500.75));
        list.add(new Customer1(102,"Anil",3200.60));

        System.out.println("Original List");
        for(Customer1 c : list)
        {
            System.out.println(c);
        }

        Collections.sort(list,new SortByNumber());
        System.out.println("\nSorted by Customer Number");
        for(Customer1 c : list)
        {
            System.out.println(c);
        }

        Collections.sort(list,new SortByName());
        System.out.println("\nSorted by Customer Name");
        for(Customer1 c : list)
        {
            System.out.println(c);
        }

        Collections.sort(list,new SortByBill());
        System.out.println("\nSorted by Customer Bill");
        for(Customer1
        		c : list)
        {
            System.out.println(c);
        }
    }
}
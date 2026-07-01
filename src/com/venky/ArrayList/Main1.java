package com.venky.ArrayList;

import java.util.ArrayList;
import java.util.Collections;

class Product implements Comparable<Product>
{
    private Integer productNumber;
    private String productName;
    private Double productPrice;

    public Product(Integer productNumber, String productName, Double productPrice)
    {
        this.productNumber = productNumber;
        this.productName = productName;
        this.productPrice = productPrice;
    }

    public Integer getProductNumber()
    {
        return productNumber;
    }

    public String getProductName()
    {
        return productName;
    }

    public Double getProductPrice()
    {
        return productPrice;
    }

    public int compareTo(Product p)
    {
        return this.productName.compareTo(p.productName);
    }

    public String toString()
    {
        return productNumber + "  " + productName + "  " + productPrice;
    }
}

public class Main1
{
    public static void main(String[] args)
    {
        ArrayList<Product> list = new ArrayList<>();

        list.add(new Product(103,"Laptop",55000.0));
        list.add(new Product(101,"Mobile",25000.0));
        list.add(new Product(102,"Camera",30000.0));

        System.out.println("Before Sorting");
        for(Product p : list)
        {
            System.out.println(p);
        }

        Collections.sort(list);

        System.out.println("\nAfter Sorting (Based on Product Name)");
        for(Product p : list)
        {
            System.out.println(p);
        }
    }
}
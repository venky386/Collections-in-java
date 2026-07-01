package com.venky.linkedlist;

import java.util.LinkedList;

class Employee
{
    int empNo;
    String name;
    double salary;

    Employee(int empNo, String name, double salary)
    {
        this.empNo = empNo;
        this.name = name;
        this.salary = salary;
    }

    public void setSalary(double salary)
    {
        this.salary = salary;
    }
}

public class EmployeeLinkedListDemo
{
    public static void main(String[] args)
    {
        LinkedList<Employee> list = new LinkedList<>();

        int n = Integer.parseInt(IO.readln("Enter number of employees you want : "));

        for(int i = 0; i < n; i++)
        {
            int empNo = Integer.parseInt(IO.readln("Enter emp no : "));
            String name = IO.readln("Enter employee name : ");
            double salary = Double.parseDouble(IO.readln("Enter employee salary : "));

            Employee e = new Employee(empNo, name, salary);
            list.add(e);
        }

        for(Employee e : list)
        {
            e.setSalary(e.salary + 5000);
        }

        System.out.println("Updated Employee Details:");

        for(Employee e : list)
        {
            System.out.println(e.empNo + " " + e.name + " " + e.salary);
        }
    }
}
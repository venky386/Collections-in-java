package com.venky.ArrayList;

import java.util.ArrayList;

record Customer(Integer custId, String custName, String pickUpLocation, String dropLocation, Integer distance, String phone) {
    public Customer {
        if(custId<=0) {
            throw new IllegalArgumentException("Customer ID must be positive.");
        }
        if(custName==null || custName.isBlank()) {
            throw new IllegalArgumentException("Customer name cannot be null or blank.");
        }
        if(pickUpLocation==null || pickUpLocation.isBlank()) {
            throw new IllegalArgumentException("Pickup location cannot be null or blank.");
        }
        if(dropLocation==null || dropLocation.isBlank()) {
            throw new IllegalArgumentException("Drop location cannot be null or blank.");
        }
        if(distance<=0) {
            throw new IllegalArgumentException("Distance cannot be negative.");
        }
        if(phone==null || phone.length()!=10) {
            throw new IllegalArgumentException("Phone number must be 10 digits only.");
        }
    }
}

class CustomerService {
    private ArrayList<Customer> customers;

    public CustomerService() {
        customers = new ArrayList<>();
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    private boolean isFirstCustomer(Customer customer) {
        for(Customer cust : customers) {
            if(cust.phone().equals(customer.phone()) && cust != customer) {
                return false;
            }
        }
        return true;
    }

    public double calculateBill(Customer customer) {
        if(isFirstCustomer(customer)) {
            return 0;
        } else if(customer.distance()<=4) {
            return 80;
        } else {
            return 80 + (customer.distance() - 4 ) * 6;
        }
    }

    public void printBill(Customer customer) {
        IO.println(customer.custName()+" Please pay your bill of Rs."+calculateBill(customer));
    }
}

public class CabCustomerServiceTester {
    public static void main(String[] args) {
        Integer size = Integer.parseInt(IO.readln("Enter size of the customers :"));
        CustomerService cs = new CustomerService();
        for(int i=0;i<size;i++) {
            try {
                Integer cId = Integer.parseInt(IO.readln("Enter customer id : "));
                String cName = IO.readln("Enter customer name : ");
                String pickUL = IO.readln("Enter PickUp Location : ");
                String dropL = IO.readln("Enter Drop Loaction : ");
                Integer dist = Integer.parseInt(IO.readln("Enter distance : "));
                String pho = IO.readln("Enter phone : ");
                Customer name = new Customer(cId, cName, pickUL, dropL, dist, pho);
                cs.addCustomer(name);
                cs.printBill(name);
            }   
                catch (IllegalArgumentException e) 
            {
                IO.println("Validation Error: " + e.getMessage());
            }
        }
    }
}

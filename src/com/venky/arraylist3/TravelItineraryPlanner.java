package com.venky.arraylist3;

public class TravelItineraryPlanner {
    public static void main(String[] args) {
        ItineraryPlanner planner = new ItineraryPlanner();
        String city1  = IO.readln("Enter City1 name : ");
        String name = IO.readln("Enter place : ");
        String schedule = IO.readln("Enter schedule : ");
        String city2  = IO.readln("Enter City2 name : ");
        String name1 = IO.readln("Enter place : ");
        String schedule1 = IO.readln("Enter schedule : ");

        Destination d1 = new Destination(city2);
        d1.addActivity(new Activity(name,schedule));
        d1.addActivity(new Activity(name,schedule));

        Destination d2 = new Destination(city2);
        d2.addActivity(new Activity(name1,schedule1));
        d2.addActivity(new Activity(name1,schedule1));

        planner.addDestination(d1);
        planner.addDestination(d2);

        for (Destination destination : planner.getDestinations()) {
            System.out.println(destination);
        }
    }
}
package com.venky.arraylist3;

import java.util.ArrayList;

public class Destination {
    private String name;
    private ArrayList<Activity> activities;

    public Destination(String name) {
        this.name = name;
        this.activities = new ArrayList<>();
    }

    public void addActivity(Activity activity) {
        activities.add(activity);
    }

    public ArrayList<Activity> getActivities() {
        return activities;
    }

    @Override
    public String toString() {
        String output = "Destination: " + name + "\n";
        for (Activity activity : activities) {
            output += "- " + activity + "\n";
        }
        return output;
    }
}
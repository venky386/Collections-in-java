package com.venky.arraylist3;

import java.util.ArrayList;

public class ItineraryPlanner 
{
  private ArrayList<Destination> destinations;

  public ItineraryPlanner() 
  {
	this.destinations = new ArrayList<>();
  }
  
  public void addDestination(Destination destination)
  {
	  destinations.add(destination);
  }
  
  public ArrayList<Destination> getDestinations()
  {
	  return destinations;
  }
  
  
}

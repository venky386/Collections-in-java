package com.venky.vector;

import java.util.Iterator;
import java.util.List;
import java.util.Vector;

record Player(Integer id, String name, Double BasePrice)
{
	
}
class IPLTeam
{
	@SuppressWarnings("unused")
	private String name;
	private final List<Player> listOfPlayers;
	
	public IPLTeam(String name) 
	{
		super();
		this.name = name;
		this.listOfPlayers = new Vector<>();
	}	
	
	public void addPlayer(Player player)
	{
		listOfPlayers.add(player);
	}
	
	public void displayPlayerList()
	{
		listOfPlayers.forEach(IO::println);
	}
	
	public  void retainOrRemove()
	{
		Iterator<Player> itr = listOfPlayers.iterator();
		
		while(itr.hasNext())
		{
			Player player = itr.next();
			
			if(player.BasePrice()>10000)
			{
				itr.remove();
			}
		}
	}	
}
public class VectorDemo6
{
  public static void main(String[] args)
  {
	IPLTeam team = new IPLTeam("SRH");
	team.addPlayer(new Player(101, "Abhi", 12000D));
	team.addPlayer(new Player(102, "travis", 10000D));
	team.addPlayer(new Player(103,"klassen",15000D));
	team.addPlayer(new Player(104,"Ishan", 8000D));
	
	team.displayPlayerList();
	
	IO.println("Remove or retain procees started");
	
	team.retainOrRemove();
	team.displayPlayerList();
  }
}

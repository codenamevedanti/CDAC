package com.demo.test;

import java.util.List;
import java.util.Scanner;

import org.hibernate.internal.build.AllowSysOut;

import com.demo.beans.Players;
import com.demo.service.PlayerService;
import com.demo.service.PlayerServiceImpl;
import com.demo.service.SportService;
import com.demo.service.SportServiceImpl;

public class TestSportPlayers {

	public static void main(String[] args) {
		PlayerService pservice=new PlayerServiceImpl();
		SportService sservice=new SportServiceImpl();
		// TODO Auto-generated method stub
        Scanner sc=new Scanner(System.in);
        int choice=0;
        do {
        	System.out.println("1.Add a new Player \n 2.Add a new Sport \n 3.Display all Players");
        	System.out.println("4.Delete player\n 5.Update players Score \n 6.Display Player in sorted order.");
        	System.out.println("7.Add a player in existing sport \n 8.Exit");
        	System.out.println("enter your choice :");
        	choice=sc.nextInt();
        	switch(choice) {
        	case 1:{
        	boolean status=	pservice.addNewPlayer();
        		if(status) {
        			System.out.println("Player added.");
        		}else {
        			System.out.println("Player not added.");
        		}
        		break;
        	}
        	case 2:{
        		boolean status=sservice.addNewSport();
        		if(status) {
        			System.out.println("New Sport added.");
        		}else {
        			System.out.println("New Sport not aded.");
        		}
        		break;
        		
        	}
        	case 3:{
        		List<Players> plist=pservice.getAllPlayers();
        		  plist.stream().forEach(System.out::println);
        		break;
        	}
        	case 4:{
        		 System.out.println("enter id of player to delete.");
        		  int pid=sc.nextInt();
        		boolean status=pservice.deleteById(pid);
        		if(status) {
        		     System.out.println("Player Daleted succesfully.");
        		}else{ 
        		 System.out.println("Player not deleted.");
        		}
        		break;
        	}
        	case 5:{
        		System.out.println("Enter the id of player to update the score:");
        		int pid=sc.nextInt();
        		System.out.println("Enter new Score:");
        		int nid=sc.nextInt();
        		boolean status=pservice.updateScore(pid,nid);
        		if(status) {
        			System.out.println("Player Score updated sucessfully.");
        		}else {
        			System.out.println("Score not updated.");
        		}
        		break;
        		
        	}
        	case 6:{
        		List<Players> plist=pservice.SortPlayersByScore();
        		plist.stream().forEach(System.out::println);
        		break;
        		
        	}
        	
        	case 7:{
        		System.out.println("Enter player id to add:");
        		int pid=sc.nextInt();
        		System.out.println("Enter the sport id to add:");
        		int sid=sc.nextInt();
        		
        		boolean status=pservice.addSportToPlayer(pid,sid);
        		if(status) {
        			System.out.println("Sport assigned to player sucessfully.");
        		}
        		else {
        			System.out.println("Sport not assigned to player.");
        		}
        		break;
        	}
        	case 8:{
        		System.out.println("Thanks for visiting.!!");
        		sc.close();
        		break;
        	}
//        	default:{
//        		System.out.println("Invalid Choice!!!!!!!!!");
//        	}
//        	
        	
        }while(choice !=8);
	}

}

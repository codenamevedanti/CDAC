package com.demo.test;

import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

import com.demo.beans.Movie;
import com.demo.service.MovieService;
import com.demo.service.MovieServiceImpl;

public class TestMovie {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner (System.in);
		MovieService mservice=new MovieServiceImpl();
		int choice=0;
		boolean status=false;
		do {
			System.out.println("1.Add a movie \n 2.Display all movies \n 3.Delete a movie id");
			System.out.println("4.Display movie by language \n 5.Sort By Collections ");
			System.out.println("6.Exit");
			System.out.println("Enter your choice:");
			choice=sc.nextInt();
			
			switch(choice) {
			case 1: 
				 status=mservice.addnewmovie();
				if(status)
					System.out.println("Movie  added successfully.");
				else
					System.out.println("Movie not added.");
				break;
				
			case 2: Map<Integer,Movie> omap=mservice.displayAll();
			       Set<Integer> keys=omap.keySet();
			       keys.forEach(m->System.out.println(m+"----->"+omap.get(m)));
			       break;
			       
			case 3:
				System.out.println("Enter movie id:");
				int mid=sc.nextInt();
			    status=mservice.deleteById(mid);
				if(status)
					System.out.println("Movie deleted succesfully.");
				else
					System.out.println("Movie not deleted.");
				break;
				
			case 4:
				System.out.println("Enter the movie language:");
				String lang=sc.next();
			
				List<Movie> mlst=mservice.displayByLang(lang);
				if(mlst.isEmpty()) {
					System.out.println("No movies found for Language"+lang);
				}
				else {
					System.out.println("movies in"+lang+"Language");
					mlst.forEach(System.out::println);
				}
				break;
				
			case 5:
				List<Movie> mlst11=mservice.sortByCollections();
				mlst11.forEach(System.out::println);
				
			
			}
			
		}while(choice != 6);
		
	}

}

package com.demo.service;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

import com.demo.beans.Movie;
import com.demo.dao.MovieDao;
import com.demo.dao.MovieDaoImpl;

public class MovieServiceImpl implements MovieService{
  private MovieDao mdao;
  public MovieServiceImpl() {
	super();
	this.mdao =  new MovieDaoImpl();
     }
	
	@Override
	public boolean addnewmovie() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the movie name:");
		String mname=sc.next();
		
		System.out.println("Enter type movie id:");
		int mid=sc.nextInt();
		
		System.out.println("Enter the movie language:");
		String lang=sc.next();
		
		System.out.println("Enter the movie collection:");
		double collection=sc.nextDouble();
		
		System.out.println("Enter the movie release year:");
		long yr=sc.nextLong();
		
		Movie m=new Movie(mname,mid,lang,collection,yr);
		return mdao.save(m);
	}

	@Override
	public Map<Integer, Movie> displayAll() {
		// TODO Auto-generated method stub
		return mdao.getAll();
	}

	@Override
	public boolean deleteById(int mid) {
		// TODO Auto-generated method stub
		return mdao.removeByID(mid);
	}

	@Override
	public List<Movie> displayByLang(String lang) {
		// TODO Auto-generated method stub
		return mdao.findByLang(lang);
	}

	@Override
	public List<Movie> sortByCollections() {
		// TODO Auto-generated method stub
		return mdao.sort();
	}

	

}

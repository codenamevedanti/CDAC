package com.demo.dao;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.demo.beans.Movie;

public class MovieDaoImpl implements MovieDao{
	private Map<Integer,Movie> moviemap=new HashMap<>();
	

	public MovieDaoImpl() {
		moviemap.put(101, new Movie("Dangal",101,"Hindi",20000,2016));
		moviemap.put(102, new Movie("GodFather",102,"English",4500,1995));
		moviemap.put(103, new Movie("RRR",103,"Telugu",18000,2022));
		moviemap.put(104, new Movie("Pinjra",103,"Marathi",25000,1956));
		
	}


	@Override
	public boolean save(Movie m) {
		// TODO Auto-generated method stub
		moviemap.put(m.getMid(), m);
		return true;
	}


	@Override
	public Map<Integer, Movie> getAll() {
		// TODO Auto-generated method stub
		return moviemap;
	}


	@Override
	public boolean removeByID(int mid) {
		// TODO Auto-generated method stub
		Movie removed =moviemap.remove(mid);
		
		return removed!= null;
	}



	@Override
	public List<Movie> findByLang(String lang) {
		List <Movie> result=new ArrayList<>();
		for(Movie m:moviemap.values()) {
			if(m.getLanguage().equalsIgnoreCase(lang)) {
				result.add(m);
			}
		}
		return result;
	}


	@Override
	public List<Movie> sort() {
//		Comparator<Movie> cm=(o1,o2)->{
//			System.out.println("In Collection Comparator"+o1.getCollection()+"------->"+o2.getCollection());
//			return Double.compare(o1.getCollection(),o2.getCollection());
//		};
		List<Movie> mlist=new ArrayList<>(moviemap.values());
		mlist.sort(Comparator.comparingDouble(Movie::getCollection));
		
		return mlist;
	}


	

}

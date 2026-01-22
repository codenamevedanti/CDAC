package com.demo.dao;

import java.util.List;
import java.util.Map;

import com.demo.beans.Movie;

public interface MovieDao {

	boolean save(Movie m);

	Map<Integer, Movie> getAll();

	boolean removeByID(int mid);

	List<Movie> findByLang(String lang);

	List<Movie> sort();

	

}

package com.demo.service;

import java.util.List;
import java.util.Map;

import com.demo.beans.Movie;

public interface MovieService {

	boolean addnewmovie();

	Map<Integer, Movie> displayAll();

	boolean deleteById(int mid);

	List<Movie> displayByLang(String lang);

	List<Movie> sortByCollections();

	

}

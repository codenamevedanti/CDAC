package com.demo.dao;

import java.util.Set;

import com.demo.beans.Sport;

public interface SportsDao {

	Set<Sport> findbysid(String[] parr);

	boolean save(Sport s);

	Sport findbysid(int sid);

}

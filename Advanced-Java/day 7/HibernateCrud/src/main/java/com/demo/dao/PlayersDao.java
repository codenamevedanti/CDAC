package com.demo.dao;

import java.util.List;
import java.util.Set;

import com.demo.beans.Players;
import com.demo.beans.Sport;

public interface PlayersDao {

	boolean save(Players p);

	List<Players> displyAll();

	boolean removeById(int pid);

	boolean update(int pid, int nid);

	List<Players> sortByScore();

	Players findById(int pid);

	boolean assignSport(Players p, Sport s);

	

}

package com.demo.service;

import java.util.List;

import com.demo.beans.Players;

public interface PlayerService {

	boolean addNewPlayer();

	List<Players> getAllPlayers();

	boolean deleteById(int pid);

	boolean updateScore(int pid, int nid);

	List<Players> SortPlayersByScore();

	boolean addSportToPlayer(int pid, int sid);

}

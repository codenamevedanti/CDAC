package com.demo.service;

import java.util.List;
import java.util.Scanner;
import java.util.Set;

import com.demo.beans.Players;
import com.demo.beans.Sport;
import com.demo.dao.PlayersDao;
import com.demo.dao.PlayersDaoImpl;
import com.demo.dao.SportsDao;
import com.demo.dao.SportsDaoImpl;

public class PlayerServiceImpl implements PlayerService{
	
	private PlayersDao pdao;
	private SportsDao sdao;
	

	public PlayerServiceImpl() {
		super();
		this.pdao = new PlayersDaoImpl();;
		this.sdao = new SportsDaoImpl();;
	}


	public boolean addNewPlayer() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a players id:");
		int pid=sc.nextInt();
		System.out.println("Enter player name:");
		String pname=sc.next();
		System.out.println("Enter the players Score:");
		int score=sc.nextInt();
		
//		String [] parr=pname.split(",");
//		Set<Sport> sset=sdao.findbysid(parr);
//		Players p=new Players(pid,pname,score,sset);
		Players p=new Players(pid,pname,score);
		return pdao.save(p);
		
		
	}


	@Override
	public List<Players> getAllPlayers() {
		 return pdao.displyAll();
	}


	@Override
	public boolean deleteById(int pid) {
		// TODO Auto-generated method stub
		return pdao.removeById(pid);
	}


	@Override
	public boolean updateScore(int pid,int nid) {
		// TODO Auto-generated method stub
		return pdao.update(pid,nid);
	}


	@Override
	public List<Players> SortPlayersByScore() {
		// TODO Auto-generated method stub
		return pdao.sortByScore();
	}


	@Override
	public boolean addSportToPlayer(int pid, int sid) {
		Players p=pdao.findById(pid);
		Sport s=sdao.findbysid(sid);
		if(p!=null && s!=null) {
			return pdao.assignSport(p,s);
		}
		return false;
	}


	

}

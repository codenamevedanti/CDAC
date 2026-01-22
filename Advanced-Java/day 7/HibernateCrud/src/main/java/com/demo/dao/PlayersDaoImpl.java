package com.demo.dao;

import java.util.List;
import java.util.Set;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.demo.beans.Players;
import com.demo.beans.Sport;

public class PlayersDaoImpl implements PlayersDao{
	static SessionFactory sf;
	static {
		sf=HibernateUtil.getMySession();
	}


	public boolean save(Players p) {
		Session session=sf.openSession();
		Transaction tr=session.beginTransaction();
		session.saveOrUpdate(p);
		tr.commit();
		session.close();
		return true;
	}


	@Override
	public List<Players> displyAll() {
		Session session=sf.openSession();
		  Transaction tr=session.beginTransaction();
		  List<Players> plist=session.createQuery("from Players",Players.class).list();
		tr.commit();
		session.close();
		return plist;
	}


	@Override
	public boolean removeById(int pid) {
		Session session=sf.openSession();
		Transaction tr=session.beginTransaction();
		boolean flag=false;
		Players p=session.get(Players.class, pid);
		if(p!=null) {
			session.delete(p);;
			flag=true;
		}
		tr.commit();
		session.close();
		return flag;
	}



	@Override
	public boolean update(int pid,int nid) {
		Session session=sf.openSession();
		Transaction tr=session.beginTransaction();
		boolean flag=false;
		Players p=session.get(Players.class, pid);
		if(p!=null) {
			p.setscore(nid);
			session.merge(p);
			flag=true;
		}
		tr.commit();
		session.close();
		return flag;
	}


	@Override
	public List<Players> sortByScore() {
		Session session=sf.openSession();
		Transaction tr=session.beginTransaction();
		List<Players> plist=session.createQuery("from Players p1 order by  p1.score desc",Players.class).list();
		tr.commit();
		session.close();
		return plist;
	}


	@Override
	public Players findById(int pid) {
		Session session=sf.openSession();
		Transaction tr=session.beginTransaction();
		Players p=session.get(Players.class, pid);
		tr.commit();
		session.close();
		return p;
	}


	@Override
	public boolean assignSport(Players p, Sport s) {
		Session session=sf.openSession();
		Transaction tr=session.beginTransaction();
		p.getSset().add(s);
		s.getPset().add(p);
		//update the player
		session.update(p);
		tr.commit();
		session.close();
		return true;
	}


	

}

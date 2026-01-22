package com.demo.dao;

import java.util.HashSet;
import java.util.Set;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.demo.beans.Sport;

public class SportsDaoImpl  implements SportsDao {
	 static SessionFactory sf=null;
	    static {
	    	sf=HibernateUtil.getMySession();
	    }

	public Set<Sport> findbysid(String[] parr) {
		Set<Sport> sset=new HashSet<>();
		Session session=sf.openSession();
		Transaction tr=session.beginTransaction();
		for(String pid:parr) {
			Sport s=session.get(Sport.class, Integer.parseInt(pid));
			 sset.add(s);
		}
		tr.commit();
		session.close();
		return sset;
	}

	

	@Override
	public boolean save(Sport s) {
		Session session=sf.openSession();
		Transaction tr=session.beginTransaction();
		session.save(s);
		tr.commit();
		session.close();
		return true;
		
	}



	@Override
	public Sport findbysid(int sid) {
		Session session=sf.openSession();
		Transaction tr=session.beginTransaction();
		Sport s=session.get(Sport.class, sid);
		return s;
	}

}

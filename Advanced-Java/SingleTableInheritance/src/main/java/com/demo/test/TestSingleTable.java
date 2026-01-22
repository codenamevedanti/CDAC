package com.demo.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.demo.beans.FourWheelers;
import com.demo.beans.TwoWheelers;
import com.demo.beans.Vehicle;

public class TestSingleTable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        SessionFactory sf=new Configuration().configure().buildSessionFactory();
        Session session=sf.openSession();
        Transaction tr=session.beginTransaction();
        
        Vehicle v1=new TwoWheelers(12,"Auotomatic",2005,"Moped");
        Vehicle v2=new FourWheelers(1223,"Manual",2009,8);
        Vehicle v3=new TwoWheelers(17,"Geared",2019,"Bike");
        Vehicle v4=new FourWheelers(1245,"Manual",2025,6);
        session.save(v1);
        session.save(v2);
        session.save(v3);
        session.save(v4);
        tr.commit();
        session.close();
        sf.close();
	}

}

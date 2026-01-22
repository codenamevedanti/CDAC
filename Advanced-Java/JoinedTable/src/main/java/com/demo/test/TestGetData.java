package com.demo.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.demo.beans.FourWheelers;
import com.demo.beans.TwoWheelers;
import com.demo.beans.Vehicle;

public class TestGetData {
	public static void main(String[] main) {
	SessionFactory sf=new Configuration().configure().buildSessionFactory();
	Session session=sf.openSession();
	Transaction tr=session.beginTransaction();
	Vehicle v1=session.get(TwoWheelers.class, 11);
	Vehicle v2=session.get(FourWheelers.class, 12);
	System.out.println(v1);
	System.out.println(v2);
	tr.commit();
	session.close();
	sf.close();
}
}

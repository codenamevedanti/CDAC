package com.demo.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.demo.beans.Course;
import com.demo.beans.Faculty;

public class TestdataGet {
	public static void main(String[] args) {
		SessionFactory sf=new Configuration().configure().buildSessionFactory();
		Session session=sf.openSession();
		Transaction tr=session.beginTransaction();
		System.out.println("before get");
		Faculty f1=session.get(Faculty.class, 1);
		System.out.println("after get");	
		System.out.println(f1);
		
		System.out.println("before get employee");
		Course c1=session.get(Course.class, 100);
		System.out.println("after get employee");	
		System.out.println(c1);
		System.out.println(c1.getFset());
		tr.commit();
		session.close();
		sf.close();

	}
}

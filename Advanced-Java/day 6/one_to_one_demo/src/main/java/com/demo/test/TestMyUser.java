package com.demo.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.demo.beans.Company;
import com.demo.beans.Employee_user;

public class TestMyUser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        SessionFactory sf=new Configuration().configure().buildSessionFactory();
        Session session=sf.openSession();
        Transaction tr=session.beginTransaction();
        
        Company c1=new Company(101,"TCS","Pune");
        Employee_user e1=new Employee_user(5091,"Shreyash",889988,c1);
        c1.setEuser(e1);
        
        Company c2=new Company(501,"Amd","Noida");
        Employee_user e2=new Employee_user(6091,"Aruna",9099988,c2);
        c2.setEuser(e2);
        
        session.save(c1);
        session.save(e1);
       session.save(c2);
        session.save(e2);
        
        tr.commit();
        session.close();
        sf.close();
	}

}

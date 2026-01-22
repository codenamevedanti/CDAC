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
        
        Company c1=new Company(1,"TCS","Pune");
        Company c2=new Company(5,"Amd","Noida");
        Employee_user e1=new Employee_user(500,"Arun",889988,c1);
        Employee_user e2=new Employee_user(600,"Aruna",9099988,c1);
        Employee_user e3=new Employee_user(700,"Tisha",998900,c1);
        Employee_user e4=new Employee_user(800,"Minal",676879,c2);
        Employee_user e5=new Employee_user(900,"Shreya",453645,c2);
        session.save(e1);
        session.save(e2);
        session.save(e3);
        session.save(e4);
        session.save(e5);
        tr.commit();
        session.close();
        sf.close();
	}

}

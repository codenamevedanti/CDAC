package com.demo.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.demo.beans.MyProduct;
import com.demo.beans.MyUser;


public class TestMyUser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
   SessionFactory sf=new Configuration().configure().buildSessionFactory();
   Session session=sf.openSession();
   Transaction tr=session.beginTransaction();
   MyUser u1=new  MyUser(300,"Revati","rrrr@gmail.com");
   MyUser u2=new MyUser(301,"Bhakti","bb@gmail.com");
   MyUser u3=new MyUser(302,"Mansi","mmm@gmail.com");
   MyProduct p1=new  MyProduct ("Screen Guard",20,4500);
   MyProduct  p2=new  MyProduct ("Charger",40,900);
   MyProduct  p3=new MyProduct(" HeadPhones",50,10000);
   session.save(u1);
   session.save(u2);
   session.save(u3);
   session.save(p1);
   session.save(p2);
   session.save(p3);
   tr.commit();
   session.close();
   sf.close();
	}

}

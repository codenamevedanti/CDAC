package com.demo.test;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.demo.beans.MyProduct;
import com.demo.beans.MyUser;

public class TestUser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         SessionFactory sf=new Configuration().configure().buildSessionFactory();
         MyUser u1=new MyUser(104,"David", "ddd@gmail.com");
         MyUser u2=new MyUser(105,"Rotcheer", "rrr@gmail.com");
         MyUser u3=new MyUser(106,"Chapel", "aaa@gmail.com");
         MyProduct p1=new  MyProduct("PenDrive",23,540);
         MyProduct p2=new  MyProduct("USBCABLES",20,7890);
         MyProduct p3=new  MyProduct("Play Station",10,840000);
         Session session=sf.openSession();
         Transaction tr=session.beginTransaction();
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

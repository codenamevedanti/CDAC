package com.demo.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.demo.beans.MyProduct;

public class TestProduct {
      public static void amin(String []args) {
    	  SessionFactory sf=new Configuration().configure().buildSessionFactory();
    	  Session session=sf.openSession();
    	  Transaction tr=session.beginTransaction();
    	  //retrieve the product
    	  MyProduct p1=session.get(MyProduct.class, 676);
    	  MyProduct p2=session.get(MyProduct.class, 677);
    	  MyProduct p3=session.get(MyProduct.class, 678);
    	  tr.commit();
    	  System.out.println(p1);
    	  System.out.println(p2);
    	  System.out.println(p3);
    	  session.close();
    	  sf.close();
      }
}

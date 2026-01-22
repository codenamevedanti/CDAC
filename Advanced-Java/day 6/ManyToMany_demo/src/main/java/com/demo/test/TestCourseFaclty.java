package com.demo.test;

import java.util.HashSet;
import java.util.Set;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.demo.beans.Course;
import com.demo.beans.Faculty;

public class TestCourseFaclty {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       SessionFactory sf=new Configuration().configure().buildSessionFactory();
       Session session=sf.openSession();
       Transaction tr=session.beginTransaction();
       Course c1=new Course(1,"Dac",6,"abc");
       Course c2=new Course(2,"DBDA",8,"xyz");
       Course c3=new Course(3,"DMC",4,"pqr");
       Course c4=new Course(4,"DESD",9,"pqrs");
       Set<Course> cset1=new HashSet<>();
       cset1.add(c1);
       cset1.add(c2);
       cset1.add(c3);
       Set<Course> cset2=new HashSet<>(); 
       cset2.add(c2);
       cset2.add(c3);
       cset2.add(c4);
       
       Faculty f1=new Faculty(100,"Ravi","java",cset1);
       Faculty f2=new Faculty(200,"Suresh","DSA",cset2);
       Faculty f3=new Faculty(300,"Megha","React",cset2);
       
       Set<Faculty> fset1=new HashSet<>();
       fset1.add(f1);
       c1.setFset(fset1);
       
       Set<Faculty> fset2=new HashSet<>();
       fset2.add(f3);
       fset2.add(f2);
       fset2.add(f1); 
       c2.setFset(fset2);
       
       Set<Faculty> fset3=new HashSet<>();
       fset3.add(f2);
       fset3.add(f3);
       c3.setFset(fset3);
       c4.setFset(fset3);
       session.save(f1);
       session.save(f2);
       session.save(f3);
      
       tr.commit();
       session.close();
       sf.close();
	}

}

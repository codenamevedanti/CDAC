package com.demo.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.demo.beans.Account;
import com.demo.beans.Players;

public class TestAutoWiring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
   ApplicationContext ctx=new ClassPathXmlApplicationContext("springconfig.xml");
   Players p1=(Players) ctx.getBean("p1");
   System.out.println(p1);
   Players p2=(Players) ctx.getBean("p2");
   System.out.println(p2);
   
   Account a1=(Account) ctx.getBean("a1");
   System.out.println(a1);
   Account a2=(Account) ctx.getBean("a2");
   System.out.println(a2);
   ((ClassPathXmlApplicationContext)ctx).close();
   
	}

}

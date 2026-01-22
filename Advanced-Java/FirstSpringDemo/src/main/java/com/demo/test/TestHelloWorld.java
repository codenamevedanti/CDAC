package com.demo.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.demo.beans.Intro;
import com.demo.beans.Student;

public class TestHelloWorld {

	public static void main(String[] args) {
		ApplicationContext ctx=new ClassPathXmlApplicationContext("springconfig.xml");
		Intro iwbean=(Intro) ctx.getBean("i");
		//System.out.println(iwbean.Introduction());
		
		Student s1=(Student) ctx.getBean("stud1");
		String msg=iwbean.Introduction();
		System.out.println(s1);
		
		Student s2=(Student) ctx.getBean("stud2");
		String msg2=iwbean.Introduction();
		System.out.println(s2);
		
		Student s3=(Student) ctx.getBean("stud3");
		String msg3=iwbean.Introduction();
		System.out.println(s3);
		
		Student s4=(Student) ctx.getBean("stud1");
		String msg4=iwbean.Introduction();
		System.out.println(s4);
		((ClassPathXmlApplicationContext) ctx).close();

	}

}

package com.demo.service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

import com.demo.beans.Sport;
import com.demo.dao.SportsDao;
import com.demo.dao.SportsDaoImpl;

public class SportServiceImpl implements SportService{
	private SportsDao sdao;
	
	public SportServiceImpl() {
		super();
		this.sdao =new SportsDaoImpl();
	}

	@Override
	public boolean addNewSport() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the sport id:");
		int sid=sc.nextInt();
		System.out.println("Enter the sport Name:");
		String sname=sc.next();
		System.out.println("Enter the sport match date(dd/mm/yyyy):");
		String matchdate=sc.next();
		LocalDate ldt=LocalDate.parse(matchdate,DateTimeFormatter.ofPattern("dd/MM/yyyy"));
		Sport s=new Sport(sid,sname,ldt);
		return  sdao.save(s);
	}

}

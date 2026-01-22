package com.demo.dao;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.List;

import com.demo.beans.Student;

public class StudentDaoImpl implements StudentDao{
         
	private static final String FILE_NAME="students.dat";
	@Override
	public void savelst(List<Student> lst) {
		try(ObjectOutputStream oos =new ObjectOutputStream(new FileOutputStream(FILE_NAME))){
			  oos.writeObject(lst);
			  System.out.println("Students serialized succesfully ot file:" +FILE_NAME);
		}
		catch(IOException e) {
			e.printStackTrace();
		}
		
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Student> loadlst() {

         List<Student> lst=null;
         try(ObjectInputStream ois=new ObjectInputStream(new FileInputStream(FILE_NAME))){
        	 lst=(List<Student>) ois.readObject();
        	 System.out.println("Students deserialized sucessfully from file.");
         } catch(IOException |ClassNotFoundException e) {
        	 e.printStackTrace();
         }
	
		return lst;
	}

}

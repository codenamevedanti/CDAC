package com.demo.dao;

import java.util.List;

import com.demo.beans.MyUser;
import com.demo.beans.Student;

public interface LoginDao {

	MyUser checkuser(String uname, String pass);

	

}

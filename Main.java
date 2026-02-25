package com.jdbc.dao;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s = new Student(101, "Hari", 89.5);
		
		StudentDAO dao = new StudentDAOImpl();
		dao.addStudent(s);
	}

}

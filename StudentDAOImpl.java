package com.jdbc.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class StudentDAOImpl implements StudentDAO {

	private String url = "jdbc:mysql://localhost:3306/school";
	private String username = "root";
	private String password = "Hardik@2003";
	
	public void addStudent(Student s) {
		String sql = "INSERT INTO student (id, name, marks) VALUES (?,?,?)";
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection conn = DriverManager.getConnection(url, username, password);
			PreparedStatement ps = conn.prepareStatement(sql);
			
			ps.setInt(1, s.getId());
			ps.setString(2, s.getName());
			ps.setDouble(3, s.getMarks());
			
			int rows = ps.executeUpdate();
			
			if (rows > 0) {
				System.out.println("Student Inserted Successfully");
			}
			ps.close();
			conn.close();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}

}

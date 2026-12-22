package com.kodnest.jdbcproblems;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
       
    	Scanner sc = new Scanner(System.in);
    	System.out.println("Enter address id, houseno, streetname, city, state, country and pincode");
    	Address addr = new Address(sc.nextInt(), sc.nextInt(), sc.next(), sc.next(), sc.next(), sc.next(), sc.nextInt());
    	
    	System.out.println("Enter student id, name, gender, age, college, university, 10th marks, 12th marks and degree marks");
    	Student stu = new Student(sc.nextInt(), sc.next(), sc.next(), sc.nextInt(), sc.next(), sc.next(), sc.nextInt(), sc.nextInt(), sc.nextInt(), addr);
    	
    	Connection conn = null;
		PreparedStatement ps1 = null;
		PreparedStatement ps2 = null;
		
		String dpath = "com.mysql.cj.jdbc.Driver";
		String url = "jdbc:mysql://127.0.0.1:3306/maven?user=root&password=root";	
		
		String sql1 = "insert into address values(?,?,?,?,?,?,?)";
		String sql2 = "insert into student values(?,?,?,?,?,?,?,?,?,?)";
		
		try {
			Class.forName(dpath);
			conn = DriverManager.getConnection(url);
			ps1 = conn.prepareStatement(sql1);
			ps2 = conn.prepareStatement(sql2);
			
			ps1.setInt(1, addr.getId());
			ps1.setInt(2, addr.getHouseno());
			ps1.setString(3, addr.getStreetname());
			ps1.setString(4, addr.getCity());
			ps1.setString(5, addr.getState());
			ps1.setString(6, addr.getCountry());
			ps1.setInt(7, addr.getPincode());
			
			ps2.setInt(1, stu.getId());
			ps2.setString(2, stu.getName());
			ps2.setString(3, stu.getGender());
			ps2.setInt(4, stu.getAge());
			ps2.setString(5, stu.getCollege());
			ps2.setString(6, stu.getUniversity());
			ps2.setInt(7, stu.getTenthmarks());
			ps2.setInt(8, stu.getTwelthmarks());
			ps2.setInt(9, stu.getDegreemarks());
			ps2.setInt(10, stu.address.getId());
			
			int nora1 = ps1.executeUpdate();
			int nora2 = ps2.executeUpdate();
			
			System.out.println(nora1 + nora2 +" row(S) are affected" );
		
		} catch (Exception e) {
			e.printStackTrace();
		}
		finally {
			
			try {
				if(conn!=null) conn.close();
				if(ps1!= null) ps1.close();
				if(ps2!= null) ps2.close();
				if(sc!=null)sc.close();
			} catch(Exception e1) {
				e1.printStackTrace();
			}
		}
    	
    }
}

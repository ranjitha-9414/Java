package com.kodnest.jdbcbatchupdate;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    	Connection conn = null;
		PreparedStatement ps = null;
		String sql = "insert into department values(?,?,?,?)";
		
		Scanner sc = new Scanner(System.in);
		String dpath = "com.mysql.cj.jdbc.Driver";
		String url = "jdbc:mysql://127.0.0.1:3306/student?user=root&password=root";		
		try {
			Class.forName(dpath);
			conn = DriverManager.getConnection(url);
			ps = conn.prepareStatement(sql);
			
			whileloop: while(true) {
				System.out.println("Enter 1 to add Details and Enter 2 to exit");
				int choice = sc.nextInt();
				
				switch(choice) {
					case 1: {
						System.out.println("Enter department id, name , location and number of employee");
						int id = sc.nextInt();
						String name = sc.next();
						String loc = sc.next();
						int noe = sc.nextInt();
						
						ps.setInt(1, id);
						ps.setString(2,name);
						ps.setString(3, loc);
						ps.setInt(4, noe);
						
						ps.addBatch();
						
						break;
					}
				
					case 2: break whileloop;
					
					default:
						System.out.println("Invalid choice");
				}
			}
			
			int res[] = ps.executeBatch();
			
			for(int i : res) {
				System.out.println(i );
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		finally {
			
			try {
				if(conn!=null) conn.close();
				if(ps!= null) ps.close();
				if(sc!=null)sc.close();
			} catch(Exception e1) {
				e1.printStackTrace();
			}
		}
    }
}

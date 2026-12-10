import java.sql.*;
import java.util.Scanner;

public class Demo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet res = null;
		Scanner sc = new Scanner(System.in);
		String dpath = "com.mysql.cj.jdbc.Driver";
		String url = "jdbc:mysql://127.0.0.1:3306/student";
		String user = "root";
		String pwd = "root";
		String sql = "select * from student where student_id =?";
		
		try {
			Class.forName(dpath);
			conn = DriverManager.getConnection(url, user, pwd);
		 ps	= conn.prepareStatement(sql);
		 
		 System.out.println("Enter the Id to fetch the data: ");
		int  uid = sc.nextInt();
		
		ps.setInt(1,uid);
		
		res = ps.executeQuery();
		
		if(res.next()) {
			System.out.println(res.getInt(1) + " " + res.getString(2) + " " + res.getInt(3));
		} else {
			System.out.println("Invalid Id: " + uid);
		}
			
		} catch(Exception e) {
			e.printStackTrace();
		}
		
		finally {
			
			try {
				if(conn!=null) conn.close();
				if(ps!= null) ps.close();
				if(res!= null)res.close();
				if(sc!=null)sc.close();
			} catch(Exception e1) {
				e1.printStackTrace();
			}
		}
	}

}

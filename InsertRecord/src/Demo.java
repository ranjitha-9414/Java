import java.sql.*;
import java.util.Scanner;

public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Connection conn = null;
		PreparedStatement ps = null;
		String sql = "insert into employee values(?,?,?,?)";
		
		Scanner sc = new Scanner(System.in);
		String dpath = "com.mysql.cj.jdbc.Driver";
		String url = "jdbc:mysql://127.0.0.1:3306/student";
		String user = "root";
		String pwd = "root";
		
		try {
			Class.forName(dpath);
			conn = DriverManager.getConnection(url, user, pwd);
			ps = conn.prepareStatement(sql);
			System.out.println("Enter emp id, name, gender and salary: ");
			int id = sc.nextInt();
			String name = sc.next();
			String gender = sc.next();
			double salary = sc.nextDouble();
			
			ps.setInt(1, id);
			ps.setString(2, name);
			ps.setString(3, gender);
			ps.setDouble(4, salary);
			
			int nora = ps.executeUpdate();
			System.out.println(nora + " row(s) is inserted");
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

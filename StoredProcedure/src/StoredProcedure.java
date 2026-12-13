 import java.sql.*;
import java.util.Scanner;
public class StoredProcedure {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Connection conn = null;
		ResultSet rs = null;
		
		CallableStatement cs = null;
		
		Scanner sc = new Scanner(System.in);
		String dpath = "com.mysql.cj.jdbc.Driver";
		String url = "jdbc:mysql://127.0.0.1:3306/student?user=root&password=root";	
		String sql = "call getStudent(?)";
		
		try {
			Class.forName(dpath);
			conn = DriverManager.getConnection(url);
			cs = conn.prepareCall(sql);
			System.out.println("Enter the marks to fetch the student details: ");
			int marks = sc.nextInt();
			
			cs.setInt(1, marks);
			boolean res = cs.execute();
			if(res == true) {
				rs = cs.getResultSet();
				while(rs.next()) {
					System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getInt(3));
				}
			} else {
				int nora = cs.getUpdateCount();
				System.out.println(nora + "row(S) affected");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		finally {
			
			try {
				if(conn!=null) conn.close();
				if(cs!= null) cs.close();
				if(sc!=null)sc.close();
				if(rs!=null) rs.close();
			} catch(Exception e1) {
				e1.printStackTrace();
			}
		}
	}
}

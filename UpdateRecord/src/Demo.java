import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Connection conn = null;
		PreparedStatement ps = null;
		String sql = "update employee set name =? where id =?";
		
		Scanner sc = new Scanner(System.in);
		String dpath = "com.mysql.cj.jdbc.Driver";
		String url = "jdbc:mysql://127.0.0.1:3306/student?user=root&password=root";		
		try {
			Class.forName(dpath);
			conn = DriverManager.getConnection(url);
			ps = conn.prepareStatement(sql);
			System.out.println("Enter id to update record: ");
			int id = sc.nextInt();
			System.out.println("Enter the new name for that id: ");
			String newName = sc.next();
			ps.setInt(2, id);
			ps.setString(1, newName);
			int nora = ps.executeUpdate();
			System.out.println(nora +" row(s) is updated");
			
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

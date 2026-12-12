import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Bank {

	public static void main(String[] args) {
		Connection conn = null;
		PreparedStatement ps1 = null;
		PreparedStatement ps2 = null;
		
		Scanner sc = new Scanner(System.in);
		String dpath = "com.mysql.cj.jdbc.Driver";
		String url = "jdbc:mysql://127.0.0.1:3306/student?user=root&password=root";	
		String sql1 = "update bank set balance = balance - ? where accountNo =? and password =?";
		String sql2 = "update bank set balance = balance + ? where accountNo =?";
		try {
			Class.forName(dpath);
			conn = DriverManager.getConnection(url);
			ps1 = conn.prepareStatement(sql1);
			ps2 = conn.prepareStatement(sql2);
			System.out.println("Enter from account Number and password: ");
			int fromAccNum = sc.nextInt();
			String password = sc.next();
			System.out.println("Enter the amount to be transferred: ");
			int amount = sc.nextInt();
			System.out.println("Enter the To account Number ");
			int toAccNum = sc.nextInt();
			ps1.setInt(1, amount);
			ps1.setInt(2, fromAccNum);
			ps1.setString(3, password);
			
			ps2.setInt(1, amount);
			ps2.setInt(2, toAccNum);
			int nora1 = ps1.executeUpdate();
			System.out.println(nora1 +" row(s) is updated");
			
			int nora2 = ps2.executeUpdate();
			System.out.println(nora2 +" row(s) is updated");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		finally {
			
			try {
				if(conn!=null) conn.close();
				if(ps1!= null) ps1.close();
				if(ps2!=null) ps2.close();
				if(sc!=null)sc.close();
			} catch(Exception e1) {
				e1.printStackTrace();
			}
		}
	}

}

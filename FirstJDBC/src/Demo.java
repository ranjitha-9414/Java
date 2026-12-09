import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try {
			
			//Step 1: Load the driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver loaded Sucessfully");
			
			//Step 2: Establish the connection
			
			Connection conn;
			conn = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/student", "root", "root");
			
			System.out.println("Connection established..");
			
			//Step 3: Create the medium
			
			Statement stmt;
			
			stmt = conn.createStatement();
			System.out.println("Statement Medium created..");
			
			//Step 4: Execute query
			
			String sql = "select * from student";
			ResultSet rs = stmt.executeQuery(sql);
			
			System.out.println("Query executed and recieved data");
			
			while(rs.next()) {
				System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getInt(3));
			}
			
		} catch(Exception e) {
			e.printStackTrace();
		}
	}

}

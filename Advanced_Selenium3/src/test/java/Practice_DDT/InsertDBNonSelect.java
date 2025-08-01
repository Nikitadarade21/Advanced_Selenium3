package Practice_DDT;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertDBNonSelect {

	public static void main(String[] args) throws SQLException {
		
		Driver driverref = new com.mysql.jdbc.Driver();
		DriverManager.registerDriver(driverref);
		
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/mysql","root","Nikita@123");
		System.out.println("***done connection****");
		
		Statement stat=conn.createStatement();

		int result=stat.executeUpdate("insert into projects values(9,'rish',34,'r@gmail.com','2020-11-15')");
				System.out.println(result);
				
		conn.close();
		System.out.println("Connection lost..");
	}

}

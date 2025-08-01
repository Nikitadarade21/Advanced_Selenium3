package Practice_DDT;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DBmysql {

	public static void main(String[] args) throws SQLException {
		Connection conn=null;
		try {
		
		Driver driverref= new com.mysql.jdbc.Driver();
		DriverManager.registerDriver(driverref);
		
		 conn =DriverManager.getConnection("jdbc:mysql://localhost:3306/mysql","root","Nikita@123");
		System.out.println("***Done with connection***");
		
		Statement stmt=conn.createStatement();
		
		ResultSet resultset=stmt.executeQuery("select * from projects");
		while(resultset.next())
		{
			System.out.println(resultset.getString(1)+"\t"+resultset.getString(2)+"\t"+resultset.getString(3));
		}
		
	}catch (Exception e) {
		System.out.println("exception..");
	}
		finally {
		conn.close();
		
		System.out.println("...closed conn..");	
		}
	}
	

}

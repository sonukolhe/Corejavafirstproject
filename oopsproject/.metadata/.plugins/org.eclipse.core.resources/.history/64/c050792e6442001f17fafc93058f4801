package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Selectrecord {
	public static void main(String[] args) {
		try {
			// step 1: to load driver class :mysql:mysql.jar
			Class.forName("com.mysql.jdbc.Driver");
			// step2:to create connection 
			Connection c=DriverManager.getConnection("jdbc:mysql://localhosht:3306/batch43jadbc","root","root");
			// step 3:to build sql query
			// insert student
			String sql="select * from JDBC";
			// step 4:
			Statement smt= c.createStatement();
			// step 5: execute
			ResultSet rs=smt.executeQuery(sql);
			while (rs.next()) {
				 int id =rs.getInt("eid");
				String name = rs.getString(2);
			int salary	= rs.getInt(2);
			System.out.println(id+""+name+""+salary);
			// step 5:
			}
			c.close();
			System.out.println("Create table");
						
		} catch (Exception e) {
			e.getStackTrace();
			
			
		}
	}


}
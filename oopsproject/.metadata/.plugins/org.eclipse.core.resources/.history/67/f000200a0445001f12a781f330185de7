package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Createtable {
	public static void main(String[] args) {
		try {
			// step 1: load driver class
			Class.forName("com.mysql.jdbc.Driver");
			// step 2:create connection
			Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch43jdbc", "root", "root");
// step 3 :to build sql query
			String sql="create table employeej (id int,name varchar(50),salary int)";
// step 4:
			Statement smt=c.createStatement();
// step 5 execute
			smt.execute(sql);
			c.close();
// step 6
			System.out.println("crete table");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}

package jdbc;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Preparestatement {
	public static void main(String[] args) {
		try {
			Class.forName("jdbc.mysql.Driver");
			Connection cn=DriverManager.getConnection("jdbc:mysql://localhost:3306/batch43jdbc","root", "root");
			String sql="insert into employej values (?,?)";
			PreparedStatement psmt=cn.prepareStatement(sql);
			Scanner sc=new Scanner(System.in);
			System.out.println("enter the employee id:");
			int eid=sc.nextInt();
			System.out.println("enter the name");
			String  name=sc.next();
			psmt.setInt(1, eid);
			psmt.setNString(2, name);
			psmt.execute();
			cn.close();
			System.out.println("success");	
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}

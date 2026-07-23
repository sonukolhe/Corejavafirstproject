package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class      Insertrecord{
    	   public static void main(String[] args) {
    		   try {
    			   // step 1 to load driver class

        		   Class.forName("com.mysql.jdbc.Driver");
        		   // step 2 TO create connection ;
        		   Connection c= DriverManager.getConnection("jdbc:mysql://localhost:3306/batch43jdbc", "root", "root");
        		   // step 3 // to  build query
        		   String sql="insert into employeej values (10,'ram',1000)";
        		   // step 4 Statement create
        		   Statement smt=c.createStatement(); 
        		   // step 5 execute
        		  smt.execute(sql);
        		  // step 6 close connection
        		  c.close();
        		  System.out.println("record iserted ");
        		   

				
			} catch (Exception e) {
				e.printStackTrace();
			}
    		   
    		   
    		   
			
		}
	

}

package com.expo.Controller;

import java.util.Scanner;

import com.expo.userservicecImplollection.Userservice;
import com.expo.userservicecollection.Userserviceimpl;

public class Usercontroller {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		boolean flag=true;
		Userservice u=new Userserviceimpl();
		while (flag) {
			System.out.println("---------------------");
			System.out.println("----------------------");
			System.out.println("1:Adduser");
			System.out.println("2:Display user");
			System.out.println("3:Update user");
			System.out.println("4:delete user");
			System.out.println("----------------------");
			System.out.println("-----------------------");
			System.out.println("----Enter your choice-----");
			int ch =s.nextInt();
			switch (ch) {
			case 1:
				u.adduser();
				break;
			case 2:
				u.Displayuser();
				break;
			case 3:
			u.Updateuser();
			break;
			case 4:
				u.Deleteuser();
			case 5:
				flag=false;
				break;
				default:
					System.out.println("Wrong choice");
					break;	
			}
		}
		s.close();
	}

}

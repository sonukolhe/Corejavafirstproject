package com.expo.userservicecollection;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import com.expo.model.User;
import com.expo.userservicecImplollection.Userservice;

public class Userserviceimpl implements Userservice {
	List<User> UserList = new ArrayList();
	User u = new User();

	@Override
	public void adduser() {
		Scanner s = new Scanner(System.in);
		System.out.println("How many Users you Want to add:-");
		int uc = s.nextInt();
		for (int i = 1; i <= uc; i++) {
			System.out.println("Enter the Uid:");
			u.setUserid(s.nextInt());
			System.out.println("Enter the user name:-");
			u.setUsername(s.next());
			System.out.println("Enter the useraddres:-");
			u.setUseraddress(s.next());
			System.out.println("Enter the user pancardno:-");
			u.setPancardno(s.next());
			System.out.println("Enter the user mobile no:-");
			u.setUsermobileno(s.nextLong());
			UserList.add(u);
			System.out.println("User added Succesfully");
		}

	}

	@Override
	public void Displayuser() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the userid:-");
		int uid = sc.nextInt();
		for (User user : UserList) {
			//User u = new User();
			if (UserList != null && uid == user.getUserid()) {
				System.out.println(user.getUsername());
				System.out.println(user.getUserid());
				System.out.println(user.getUseraddress());
				System.out.println(user.getPancardno());
				System.out.println(user.getUsermobileno());

			}
		}

	}

	@Override
	public void Updateuser() {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the userid:-");
		int uid=sc.nextInt();
		for (User user :UserList) {
			boolean flag=true;
	System.out.println("Enter your choice you want to update");
	System.out.println("1:Username");
	System.out.println("2:UserAddress");
	System.out.println("3:Usermobileno");
	int ch =sc.nextInt();
switch (ch) {
case 1:
updateusermobileno();
break;
case 2:
	updateusername();
	break;
case 3:
	updateuserAddres();
case 4:
	flag=false;
	default:
		System.out.println("Wrong choice");
		break;
	
		
	}
			
		}		
			
		}
		

	private void updateusername() {
		Scanner sc= new Scanner(System.in);
	System.out.println("Enter your new name");	
	u.setUsername(sc.next());
	}
	private void updateusermobileno() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your new mobileno");
		u.setUsermobileno(sc.nextLong());
	}
	private void updateuserAddres() {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter your new Address:-");
		u.setUseraddress(sc.next());
	}

	@Override
	public void Deleteuser() {

	}

}

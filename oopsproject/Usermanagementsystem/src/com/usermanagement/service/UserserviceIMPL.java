package com.usermanagement.service;

import java.util.InputMismatchException;
import java.util.Scanner;

import com.exponent.model.User;
import com.exponent.userserviceimpl.Userservice;

public class UserserviceIMPL implements Userservice {
//	User U=new User();
	public User u[] = new User[5];

	private int getuserid() {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the userid:");
		int userid = 0;
		try {
			userid = sc.nextInt();
			String stringvalue= String.valueOf(userid);
			boolean flag=false;
			if(stringvalue.length()==3) {
				flag=true;
			}
			if(!flag) {
				System.out.println("Invalid id please try 3 digits Only");
				return getuserid();
			}
			return userid;
		} catch (InputMismatchException e) {
			System.out.println("invalid input please trywith integerno");
			return getuserid();
		}
	//	return userid;
	}
	@Override
	public void adduser() {
		System.out.println("How many user you want to add:-");
		Scanner s = new Scanner(System.in);
		int us = s.nextInt();
		for (int i = 0; i < us; i++) {
			User user = new User();
			System.out.println("Enter the uid:-");
			user.setUid(getuserid());
			System.out.println("Enter the name:-");
			user.setUname(s.next());
			System.out.println("Enter the adress:-");
			user.setAdress(s.next());
		//	System.out.println("Enter the mobile no:-");
			user.setUsermobileno(getmobileno());
			
			//System.out.println("Enter the salary:-");
			user.setUsalary(getsalary());
			u[i] = user;
			System.out.println("**Registration success**");
		}
	//	s.close();
	}

	private long getmobileno() {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the mobile no");
		long contactno = 0;
		try {
			contactno = s.nextLong();
			String stringvalue=String.valueOf(contactno);
			boolean flag=false;
			if(stringvalue.length()==12&& stringvalue.startsWith("91")) {	
				flag=true;
			}
			if (!flag) {
			
					System.out.println("Invalid mobile no please  try startwith 91");
					return getmobileno();		
		}	
			return contactno;
	
			
		} catch (Exception e) {
			System.out.println("invalid input please trywith Numbers");
			return getmobileno();
		}
	//	return contactno;
	}

private double getsalary() {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the user salary");
		double salary = 0;
		try {
			salary = s.nextDouble();
		} catch (Exception e) {
			System.out.println("invalid input please try again");
			return getsalary();
		}
		return salary;
	}
private String getusername() {
	Scanner s =new Scanner(System.in);
//	System.out.println("Enter the username");
	String username=s.next();
	char allchars[]=username.toCharArray();
	boolean flag=false;
	for (int i=0; i <allchars.length; i++) {
			if ((allchars[i] >= 'a' && allchars[i] <= 'z') || (allchars[i] >= 'A' && allchars[i] <= 'Z')) {
			    flag = true;
			}		
		
			if(!flag) {
				System.out.println("Invalid username must be in char");
				return getusername();
			}
		}
		return username;
}

	@Override
	public void Displayuser() {
		Scanner sc = new Scanner(System.in);

		int entereduserid =getvalidUserID();
	if (entereduserid==getvalidUserID())						
		System.out.println("Enter your userid");
		
		for (User us : u) {
			if (us != null ) {
				System.out.println("Userid:-" + us.getUid());
				System.out.println("Username:-" + us.getUname());
				System.out.println("User address" + us.getAdress());
				System.out.println("Usrmobileno:-" + us.getUsermobileno());
				System.out.println("Usersalary:-" + us.getUsalary());
				}
			}
		}
	
	@Override
	public void Updateuser() {
		for (User user : u) {	
			if (user != null) {
				Scanner s = new Scanner(System.in);
				boolean flag=true;
				System.out.println("Enter your choice you want to Update");
			System.out.println("1:Name");
		System.out.println("2:mobileno");
		int ch =s.nextInt();
		switch (ch) {
		case 1:
			updatename();
			System.out.println("yourupdate name is"+user.getUname());
			break;
		case 2:
			updatemobileno();
			System.out.println("yourupdated mobile no is"+getmobileno());
		case 3:
			flag=false;
			default:
				System.out.println("Wrong choice");
				break;
		}
		if(!flag) {
			}
			}
		}
		}

	
	private void updatename() {
	Scanner s=new Scanner(System.in);
	for (User user : u) {	
		if (user != null) {
	System.out.println("Enter your new name");
	user.setUname(s.next());
		}
	}
	}
private  void updatemobileno() {
	for (User user : u) {
		if (user != null) {
	Scanner s=new Scanner(System.in);
	System.out.println("Enter your new mobile no");
	user.setUsermobileno(s.nextLong());
		}
	}
}
	@Override
	public void deleteUser() {
		int uid = getvalidUserID();
		int cnt = 0;
		for (User user : u) {
			if (user != null && uid == user.getUid()) {
				break;
			} else {
				cnt++;
			}
		}
		u[cnt] = null;

	}

	private int getvalidUserID() {
		Scanner sc = new Scanner(System.in);
	System.out.println("Enter user id:");
		int userid = sc.nextInt();
		boolean flag = false;
		for (User user : u) {
			if (user != null && userid == user.getUid()) {
				flag = true;
			}
		}
		if (!flag) {
			System.out.println("invalid id");
			return getvalidUserID();
		}
		return userid;
	}

}

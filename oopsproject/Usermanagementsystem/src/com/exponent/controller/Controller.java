package com.exponent.controller;

import java.util.Scanner;

import com.exponent.userserviceimpl.Userservice;
import com.usermanagement.service.UserserviceIMPL;

public class Controller {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		boolean flag = true;
		Userservice US = new UserserviceIMPL();
		while (flag) {
			System.out.println("|----------------- |");
			System.out.println("|------------------|");
			System.out.println("|1:  addUser       |");
			System.out.println("|2:  Display user  |  ");
			System.out.println("|3:Update User     |   ");
			System.out.println("|4:Delette User    |  ");
			System.out.println("|5:Exit            |   ");
			System.out.println("|------------------|");
			System.out.println("|------------------|");
			System.out.println("***Enter your choice ***");
			int ch=(getchoice());
			switch(ch) {
			case 1:
				US.adduser();
				break;
			case 2:
				US.Displayuser();
				break;
			case 3:
				US.Updateuser();
				break;
			case 4:
				US.deleteUser();
				break;
			case 5:
				flag =false;
				break;
				default:
				System.out.println("Wrong choice");
				break;
				
			}
			
		//		System.out.println("Application end");
			
			}
			s.close();

		}

	private static int getchoice() {
	Scanner sc=new Scanner(System.in);
	int entredchoice=0;
		try { 
		entredchoice=sc.nextInt();		
		} catch (Exception e) {
			System.out.println("invalid input please try with digit");
			return getchoice();
		}
		return entredchoice;
	}

	}



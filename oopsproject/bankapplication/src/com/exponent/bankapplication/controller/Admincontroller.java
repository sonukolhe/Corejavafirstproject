package com.exponent.bankapplication.controller;


import java.util.InputMismatchException;
import java.util.Scanner;

import com.exponent.bankaplication.serviceimpl.Hdfc;
import com.exponent.bankappliaction.service.RBI;

public class Admincontroller {
	public static void main(String[] args) {
		System.out.println("****WELCOME TO Hdfc bank*****");
		Scanner sc = new Scanner(System.in);
		boolean flag = true;
		RBI rbi = new Hdfc();
		while (flag) {
			System.out.println("|----------------------|");
			System.out.println("|----------------------|");
			System.out.println("|1: create bank account|");
			System.out.println("|2: showAccount details|");
			System.out.println("|3:showAccount balance | ");
			System.out.println("|4: withdrawmoney      | ");
			System.out.println("|5:depositmoney        |");
			System.out.println("|6:updateAcountddetails|");
			System.out.println("|7:......exit..........|");
			System.out.println("|----------------------|");
			System.out.println("|- --------------------| ");
		int ch=accountNoInput();
			
		switch(ch) {
			case 1:
				rbi.registerAccontdetails();
				break;
			case 2:
				rbi.showAccountdetails();
				break;
			case 3:
				rbi.showAccountbalance();
				break;
			case 4:
				rbi.withdrawmoney();
				break;
			case 5:
				rbi.depositmoney();
				break;
			case 6:
				rbi.updateaccountdetails();
				break;
			case 7:
				flag = false;
				break;
			default:
				System.out.println("Wromg choice  ");
				break;
			}
			
		}while(flag);
		System.out.println("Bank Application end");

	}
	private static int accountNoInput() {
		System.out.println("***Enter your choice****");
		Scanner sc=new Scanner(System.in);
		int ch=0;
try {
	 ch = sc.nextInt();
} catch (InputMismatchException e) {
	System.out.println("Invalid input please try with digits only");
	sc.next();
	return accountNoInput();
	
}
		
		return ch;
	}
	private static int extractedmethod() {
		Scanner sc=new Scanner(System.in);
		System.out.println("choose option from above menu:");
		int ch =0;//1
		try {
		ch=sc.nextInt()	;
		}catch(InputMismatchException e){
			System.out.println("invalid input format try with numbers only");
			return extractedmethod();
		}
		return ch;
		
		}
		
	}


package com.mahindra.bankapplication.serviceimple;
import com.mahindra.bankapplication.service.RBI;
import com.mahindra.bankapplication.model.Account;
import java.util.Scanner;
public class Idfc implements RBI{
	Scanner s=new Scanner(System.in);
	Account A=new Account();

	@Override
	public void registeraccount() {
		Scanner s=new Scanner(System.in);
		System.out.println("enter your Account no");
		int Accno=s.nextInt();
		A.setAccountno(Accno);
		System.out.println("enter your name");
		String name=s.next();
		A.setAccountname(name);
		System.out.println("enter your adharcard no");
		long adharno=s.nextLong();
		A.setAdharcard(adharno);
		System.out.println("enter your pancard no");
		String panno=s.next();
		A.setPancard(panno);
		System.out.println("enter your contact no");
		long contactno=s.nextLong();
		A.setContact(contactno);
		System.out.println("enter Account balance");
		double accountbalance=s.nextDouble();
		A.setAccountbalance(accountbalance);
		System.out.println("*****Account registration success****");
		
		
	
		
	}

	@Override
	public void showaccountdetails() {
		
		Scanner s= new Scanner (System.in);
		System.out.println("enter your account no");
		int accno=s.nextInt();
		if (A.getAccountno()==accno) {
		System.out.println("name:"+A.getAccountname());
		System.out.println("contactno:"+A.getContact());
		System.out.println("adharcard:"+A.getAdharcard());
		System.out.println("pancard:"+A.getPancard());
		System.out.println("balance"+A.getAccountbalance());
	}
		else {
			System.out.println("Account doesnt exit!!!!!!");
		}
		
		
		
		
	}

	@Override
	public void depositmoney() {
		
		
	}

	@Override
	public void withdrawmoney() {
	
		
	}

	@Override
	public void updateaccountdetails() {
	
	}
}

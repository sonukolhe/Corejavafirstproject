package com.exponentserviceimple;

import com.exponentservice.Rbi;
import java.util.Scanner;
import com.exponentmodel.Account;

public class kotak implements Rbi {

	Scanner s = new Scanner(System.in);
	Account a[] = new Account[2];// account array

	@Override
	public void registeraccountdetails() {
		System.out.println("how many accounts you want to add:-");
		int u = s.nextInt();
		for (int i = 0; i < u; i++) {
			Account ac = new Account();
			System.out.println("enter the" + (i + 1) + "Account no:-");

			ac.setAccountno(s.nextLong());

			System.out.println("enter the account name:-");

			ac.setAccounname(s.next());
			System.out.println("enteryour address");
			ac.setAddress(s.next());
			System.out.println("enter your balance");
			ac.setAccountbalance(s.nextDouble());
			System.out.println("enter your conact no");
			ac.setContactno(s.nextLong());
			System.out.println("enter your pannnnno");
			ac.setPanno(s.next());
			System.out.println("enteryour adharno");
			ac.setAdharno(s.nextLong());
			a[i] = ac;
			System.out.println("******Account successfully created ******");

		}
	}

	@Override
	public void showaccountdetails() {
		// Scanner s = new Scanner(System.in);

		System.out.println("account no for vertification");
		int acn = s.nextInt();
		for (Account acc : a) {
			if (acc != null && acc.getAccountno() == acn) {
				System.out.println("enter the account name :-" + acc.getAccounname());
				acc.getAccounname();
				System.out.println("enter your mobile no" + acc.getAccountno());
				acc.getContactno();
				System.out.println("enter your adharno" + acc.getAdharno());
				acc.getAdharno();
				System.out.println("enter your panno" + acc.getPanno());
				acc.getPanno();
				System.out.println("enter your acountbalance" + acc.getAccountbalance());
			}

		}
	}

	@Override
	public void showaccountbalance() {

		System.out.println("account no for vertification");
		int acn = s.nextInt();
		for (Account acc : a) {
			if (acc != null && acc.getAccountno() == acn) {
				System.out.println("enter your balance is:-" + acc.getAccountbalance());

			}
		}

	}

	@Override
	public void withdrawmoney() {

		System.out.println("account no for vertification");
		int acn = s.nextInt();
		for (Account acc : a) {
			if (acc != null && acc.getAccountno() == acn) {
				System.out.println("enter your withdraw amount");
				int wa = s.nextInt();
				if (wa < acc.getAccountbalance())
					;
				double tb = acc.getAccountbalance();
				tb = tb - wa;// 1000-500=500;
				acc.setAccountbalance(tb);
				System.out.println("suceesful your withdraw amount");
			} else {
				System.out.println("insufficent balance!!!!!");
			}
		}

	}

	@Override
	public void depositmoney() {
		System.out.println("enter your account no");
		int acn = s.nextInt();
		for (Account acc : a) {
			if (acc != null && acc.getAccountno() == acn) {
				System.out.println("enter amount deposit:");
				double amount = s.nextDouble();
				double newbalance = acc.getAccountbalance() + amount;
				acc.setAccountbalance(newbalance);
				System.out.println("deposit successful updated balance:+new amount");
			}
		}
	}

	@Override
	public void updateacountdetails() {
		System.out.println("enter account no to updatedetails");
		int acn = s.nextInt();
		for (Account acc : a) {
			if (acc != null && acc.getAccountno() == acn) {
				System.out.println("enter your updated accountno");
				acc.setAccountno(acn);
			}
			System.out.println("enter the change your mobile no");
			acc.setContactno(s.nextLong());
		}

	}

}

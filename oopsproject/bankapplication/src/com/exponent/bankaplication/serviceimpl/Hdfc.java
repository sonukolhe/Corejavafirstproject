
package com.exponent.bankaplication.serviceimpl;

import com.exponent.bankappliaction.service.*;
import com.exponent.bankapplication.model.Account;

import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.jar.Attributes.Name;

public class Hdfc implements RBI {
	// Scanner s = new Scanner(System.in);
//	Account ac = new Account();
	Account[] array = new Account[2];

	private int getAccountnumber() {
		System.out.println("enter your account no");
		Scanner sc = new Scanner(System.in);
		int acno = 0;
		try {
			acno = sc.nextInt();
		} catch (InputMismatchException e) {
			System.out.println("invalid input please try with integerno:");
			sc.next();
			return getAccountnumber();

		}
		// int accno = s.nextInt();
		if (acno > 5555 && acno < 55555) {
			System.out.println("valid account no");
			return acno;
		} else {
			System.out.println("invalid account no plese try again");
			return getAccountnumber();
		}
	}

	private String getname() {
		Scanner s = new Scanner(System.in);
		System.out.println("enter your name");
		String name = s.next();
		char c = name.charAt(0);
		if (c > 65 && c < 90 && name.length() == 9) {
			System.out.println("valid name");
			return name;
		} else {
			System.out.println("invalid name");
			return getname();
		}
	}

	private String getadharcardno() {
		Scanner s = new Scanner(System.in);
		System.out.println("enter your aadharcard no");
		String adharno = s.next();
		if (adharno.length() == 10 && adharno.startsWith("4444")) {

			System.out.println("valid adharcard no");
			return adharno;

		} else {
			System.out.println("invalid adharno");
			return getadharcardno();
		}

	}

	private String getpancardno() {
		Scanner s = new Scanner(System.in);

		System.out.println("enter your pancard no");
		String panno = s.next();
		if (panno.length() == 10) {
			System.out.println("valid panno");
			return panno;
		} else {
			System.out.println("invalid pancard no");
			return getpancardno();
		}

	}

	private long getmobileno() {
		System.out.println("enter your mobileno");
		Scanner sc = new Scanner(System.in);
		long cn = 0;
		try {
			cn = sc.nextLong();
		} catch (InputMismatchException e) {

			System.out.println("invalid input please try with integer no:");
			// sc.next();
			return getmobileno();
		}
		// long cn=s.nextLong();
		String str = String.valueOf(cn);
		if (str.length() == 12 && str.startsWith("91")) {

			System.out.println("valid contact no");
			return cn;

		} else {
			System.out.println("invalid contact no");
			return getmobileno();
		}
	}

	private double getAccountbalance() {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter your Account balance");
		double accountbalance = 0;
		try {
			accountbalance = sc.nextDouble();

		} catch (InputMismatchException e) {
			System.out.println("invalid input please try again:");

			return getAccountbalance();
		}
		return accountbalance;
	}
private double getwithdrawbalance() {
	Scanner sc = new Scanner(System.in);
	double withdrawbalance = 0;
	try {
		withdrawbalance = sc.nextDouble();
	} catch (InputMismatchException e) {
		System.out.println("invalid input pls try again");
		return getwithdrawbalance();
	}
	return withdrawbalance;

}

	@Override
	public void registerAccontdetails() {
		System.out.println("creating an accounts");
		for (int i = 0; i < array.length; i++) {
			Account a = new Account();

			// System.out.println("enter your Accountno");
			// int accno=s.nextInt();
			a.setAccountno(getAccountnumber());
			// System.out.println("enter your name");
			// String name=s.next();
			a.setName(getname());
			// System.out.println("enter your Adharcard no");
			// String adharno=s.next();
			a.setAdharcardno(getadharcardno());
			// System.out.println("enter your pancard no");
			// String panno = s.next();
			a.setPanno(getpancardno());
			// System.out.println("enter your contact no");
			// long contactno = s.nextLong();
			a.setContactno(getmobileno());

			// double accountbalance = getAccountbalance();
			a.setAccountbalance(getAccountbalance());
			array[i] = a;

			System.out.println("*******Account registration Success*******");
		}
	}

	@Override
	public void showAccountdetails() {
		for (Account account : array) {

			// System.out.println(a.getAccounbalance());

			// System.out.println("enter your Acccount no");
			Scanner sc = new Scanner(System.in);
			int enteredAccountno = enteredAccountno();
			if (account.getAccountno() == enteredAccountno) {
				System.out.println("Account details are:" + account);

			} else {
				System.out.println("invalid account no pls try again");

			}
		}
	}

	private int enteredAccountno() {
		Scanner s = new Scanner(System.in);
		System.out.println("enter your Accounno");
		int enteredAccountno = 0;
		try {
			enteredAccountno = s.nextInt();

		} catch (InputMismatchException e) {
			System.out.println("invalid input please try with digit");
			return enteredAccountno();
		}
		return enteredAccountno;
	}

	@Override
	public void showAccountbalance() {
		Scanner sc = new Scanner(System.in);

		for (Account account : array) {
			// System.out.println("enter your Account no");
			int enterdaccountno = enteredAccountno();
			if (account.getAccountno() == enterdaccountno) {
				System.out.println("currentAccountbalanceis" + account.getAccounbalance());
			} else {
				System.out.println("invalid account no");
			}
		}
	}

	private int showAcountbalance() {
		Scanner sc = new Scanner(System.in);
		int accountbalance = 0;
		try {
			accountbalance = sc.nextInt();
		} catch (InputMismatchException e) {
			System.out.println("invalid input please try again:");
			return showAcountbalance();
		}
		return accountbalance;
	}

	@Override
	public void withdrawmoney() {
		Scanner s = new Scanner(System.in);
		// System.out.println("enter account no");
		int enteredAccountno = enteredAccountno();
		boolean flag = false;
		for (Account account : array) {
			if (enteredAccountno == account.getAccountno()) {
				System.out.println("enter your amount you want to withdraw");
				double withdrawAmount = s.nextDouble();
				flag = true;
				if (account.getAccounbalance() >= withdrawAmount) {
					double updatebalance = account.getAccounbalance() - withdrawAmount;
					account.setAccountbalance(updatebalance);
					System.out.println("your current balance is:" + account.getAccounbalance());

					// }else {
					// System.out.println("insufficent balance withdrawl cancelled");
				}
				break;
			}
		}
		if (!flag) {

			System.out.println("lnvalid account no");
		}
	}



	@Override
	public void depositmoney() {
		Scanner s = new Scanner(System.in);
		int enteredaccountno = enteredAccountno();
		boolean flag = false;
		for (Account account : array) {
			if (enteredaccountno == account.getAccountno()) {
				flag = true;
				System.out.println("how much amount you want to deposit");
				double newamount = s.nextDouble();
				double newbalance = account.getAccounbalance() + newamount;
				account.setAccountbalance(newbalance);
				System.out.println("your Currentbalance is:" + newbalance);
				//break;
			}
		}
		if (!flag) {
			System.out.println("invalid account no");

		}
	}

	@Override
	public void updateaccountdetails() {
		Scanner s = new Scanner(System.in);
		// Account ac=new Account();
		for (Account account : array) {
			System.out.println("Please Enter your account no");

			int ano = s.nextInt();
			if (ano == account.getAccountno()) {
				System.out.println("valid account no");
				// }else {
				// System.out.println("invalid account no");
				boolean flag = true;
				System.out.println("enter your choice you want to update:");

				System.out.println("1:name ");
				System.out.println("2:mobile no");
				System.out.println("3:exit");
				int ch = s.nextInt();
				switch (ch) {
				case 1:
					updatename();
					System.out.println("your update name is:" + account.getName());
					break;
				case 2:
					updatemobileno();
					System.out.println("your update mobile no" + account.getContactno());
					break;
				case 3:
					flag = false;
				default:
					System.out.println("wrong choice");
					break;
				}
				if (!flag) {
				}
			}
		}
	}

	private void updatename() {
		Scanner s = new Scanner(System.in);
		for (Account account : array) {
			System.out.println("please enter new name");
			String Updatename = s.next();
			account.setName(Updatename);
		}
	}

	private void updatemobileno() {
		Scanner s = new Scanner(System.in);
		for (Account account : array) {
			System.out.println("enter your new mobileno");
			long cn = s.nextLong();
			account.setContactno(cn);
		}
	}

	private void updateadharcardno() {
		Scanner s = new Scanner(System.in);
		for (Account acc : array) {
			System.out.println("enter your new adharcardno");
			String adharno = s.next();
			acc.setAdharcardno(adharno);
		}

	}
}

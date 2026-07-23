package com.mahindra.bankapplication.model;

public class Account {
	private int Accountno;
	private String Accountname;
	private long adharcard;
	public String getAccountname() {
		return Accountname;
	}
	public void setAccountname(String accountname) {
		Accountname = accountname;
	}
	private String pancard;
	private long contact;
	private double Accountbalance;
	public int getAccountno() {
		return Accountno;
	}
	public void setAccountno(int accountno) {
		Accountno = accountno;
	}
	public long getAdharcard() {
		return adharcard;
	}
	public void setAdharcard(long adharcard) {
		this.adharcard = adharcard;
	}
	public String getPancard() {
		return pancard;
	}
	public void setPancard(String pancard) {
		this.pancard = pancard;
	}
	public long getContact() {
		return contact;
	}
	public void setContact(long contact) {
		this.contact = contact;
	}
	public double getAccountbalance() {
		return Accountbalance;
	}
	public void setAccountbalance(double accountbalance) {
		Accountbalance = accountbalance;
	}

}

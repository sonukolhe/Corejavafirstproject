package com.exponent.bankapplication.model;

public class Account {
	/*
	**@author:sonali kolhe
	*@category:bankapplication
	*@date:24/5/24
*/
private int Accountno;
private String name;
private String adharcardno;
private String panno;
private long contactno;
private double accountbalance;
public int getAccountno() {
	return Accountno;
}
public void setAccountno(int accountno) {
	Accountno = accountno;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getAdharcardno() {
	return adharcardno;
}
public void setAdharcardno(String adharcardno) {
	this.adharcardno = adharcardno;
}
public String getPanno() {
	return panno;
}
public void setPanno(String panno) {
	this.panno = panno;
}
public long getContactno() {
	return contactno;
}
public void setContactno(long contactno) {
	this.contactno = contactno;
}
public double getAccounbalance() {
	return accountbalance;
}
public void setAccountbalance(double accounbalance) {
	this.accountbalance = accounbalance;
}
@Override
public String toString() {
	return "Account [Accountno=" + Accountno + ", name=" + name + ", adharcardno=" + adharcardno + ", panno=" + panno
			+ ", contactno=" + contactno + ", accounbalance=" + accountbalance + ", getAccountno()=" + getAccountno()
			+ ", getName()=" + getName() + ", getAdharcardno()=" + getAdharcardno() + ", getPanno()=" + getPanno()
			+ ", getContactno()=" + getContactno() + ", getAccounbalance()=" + getAccounbalance() + ", getClass()="
			+ getClass() + ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
}

}
 
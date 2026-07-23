package com.exponent.model;

public class User {
	private int uid;
	private String uname;
	private String adress;
	private double usalary;
	private long usermobileno;
	public int getUid() {
		return uid;
	}
	public void setUid(int uid) {
		this.uid = uid;
	}
	public String getUname() {
		return uname;
	}
	public void setUname(String uname) {
		this.uname = uname;
	}
	public String getAdress() {
		return adress;
	}
	public void setAdress(String adress) {
		this.adress = adress;
	}
	public double getUsalary() {
		return usalary;
	}
	public void setUsalary(double usalary) {
		this.usalary = usalary;
	}
	public long getUsermobileno() {
		return usermobileno;
	}
	public void setUsermobileno(long usermobileno) {
		this.usermobileno = usermobileno;
	}
	@Override
	public String toString() {
		return "User [uid=" + uid + ", uname=" + uname + ", adress=" + adress + ", usalary=" + usalary
				+ ", usermobileno=" + usermobileno + ", getUid()=" + getUid() + ", getUname()=" + getUname()
				+ ", getAdress()=" + getAdress() + ", getUsalary()=" + getUsalary() + ", getUsermobileno()="
				+ getUsermobileno() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + ", toString()="
				+ super.toString() + "]";
	}
	

}

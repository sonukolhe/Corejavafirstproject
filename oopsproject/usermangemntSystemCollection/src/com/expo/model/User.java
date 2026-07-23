package com.expo.model;

public class User {
	private int userid;
	private String username;
	private String Useraddress;
	private long usermobileno;
	private String pancardno;
	public int getUserid() {
		return userid;
	}
	public void setUserid(int userid) {
		this.userid = userid;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getUseraddress() {
		return Useraddress;
	}
	public void setUseraddress(String useraddress) {
		Useraddress = useraddress;
	}
	public long getUsermobileno() {
		return usermobileno;
	}
	public void setUsermobileno(long usermobileno) {
		this.usermobileno = usermobileno;
	}
	public String getPancardno() {
		return pancardno;
	}
	public void setPancardno(String pancardno) {
		this.pancardno = pancardno;
	}
	@Override
	public String toString() {
		return "User [userid=" + userid + ", username=" + username + ", Useraddress=" + Useraddress + ", usermobileno="
				+ usermobileno + ", pancardno=" + pancardno + "]";
	}
//	public void setPancardno(String next) {
		// TODO Auto-generated method stub
		
	}



package serlizationinInheritance;

import java.io.Serializable;

public class Child implements Serializable {
	
	private int cid;
	
	transient  String  cname;
	
	@Override
	public String toString() {
		return "Child [cid=" + cid + ", cname=" + cname + "]";
	}
	public int getCid() {
		return cid;
	}
	public void setCid(int cid) {
		this.cid = cid;
	}
	public String getCname() {
		return cname;
	}
	public void setCname(String cname) {
		this.cname = cname;
	}
	

}

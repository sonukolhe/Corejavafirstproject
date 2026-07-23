package comparableandcomprator;

import java.util.Comparator;

public class Employee {
	private int eid;
	private String ename;
	private double eprice;
	public int getEid() {
		return eid;
	}
	public void setEid(int eid) {
		this.eid = eid;
	}
	public String getEname() {
		return ename;
	}
	public void setEname(String ename) {
		this.ename = ename;
	}
	public double getEprice() {
		return eprice;
	}
	public void setEprice(double eprice) {
		this.eprice = eprice;
	}
	public Employee(int eid, String ename, double eprice) {
		super();
		this.eid = eid;
		this.ename = ename;
		this.eprice = eprice;
	}
	@Override
	public String toString() {
		return "Employee [eid=" + eid + ", ename=" + ename + ", eprice=" + eprice + "]";
	}

		
		
	

	}
	
	
	



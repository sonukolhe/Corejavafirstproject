package Mapmethod;


public class Employee{
	
	private String empname;
	private int empage;
	private double salary;
	private int eid;
	public Employee(String empname, int empage, double salary, int eid) {
		super();
		this.empname = empname;
		this.empage = empage;
		this.salary = salary;
		this.eid = eid;
		
		
	}
	@Override
	public String toString() {
		return "Employee [empname=" + empname + ", empage=" + empage + ", salary=" + salary + ", eid=" + eid + "]";
	}
	public String getEmpname() {
		return empname;
	}
	public void setEmpname(String empname) {
		this.empname = empname;
	}
	public int getEmpage() {
		return empage;
	}
	public void setEmpage(int empage) {
		this.empage = empage;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public int getEid() {
		return eid;
	}
	public void setEid(int eid) {
		this.eid = eid;
	}


}
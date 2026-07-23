package Logicalprogram;

public class Employee {
	private int eid;
	private String ename;
	private int age;
	private double salary;
	private String dept;
	
	public Employee(int eid, String ename, int age, double salary) {
		super();
		this.eid = eid;
		this.ename = ename;
		this.age = age;
		this.salary = salary;
	}
	public int getEid() {
		return eid;
	}
	public Employee(int eid, String ename, int age, double salary, String dept) {
		super();
		this.eid = eid;
		this.ename = ename;
		this.age = age;
		this.salary = salary;
		this.dept = dept;
	}
	public String getDept() {
		return dept;
	}
	public void setDept(String dept) {
		this.dept = dept;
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
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "Employee [eid=" + eid + ", ename=" + ename + ", age=" + age + ", salary=" + salary + ", dept=" + dept
				+ "]";
	}
	

}

package Comparable;

public class Employee implements Comparable<Employee> {

	private int eid;
	private String ename;
	private double salary;

	public Employee(int eid, String ename, double salary) {
		super();
		this.eid = eid;
		this.ename = ename;
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Employee [eid=" + eid + ", ename=" + ename + ", salary=" + salary + "]";
	}
	
// sorting based on name
	@Override
	public int compareTo(Employee o) {
		//in stringclass allready logic write 
		
		return this.ename.compareTo(o.ename);
	}
// sorting based on id
	
//	@Override
//	public int compareTo(Employee o) {
//
//		if (this.eid > o.eid) {
//			return +1;
//		} else if (this.eid < o.eid) {
//			return -1;
//
//		} else {
//			return 0;
//		}

	}



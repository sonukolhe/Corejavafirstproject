package Setterandgetter;

public class Employee {

	private int id;
	private float salary;
	private String name;
	private String address;
	
	public void setname (String empname) {
		name=empname;
		
	}
		public String getname() {
			return name;
		}
		public void setsalary(float empsalary) {
			salary=empsalary;
	}
public float getsalary() {
	return salary;
}
public void setid(int empid) {
	id=empid;
}
public int getid () {
	return id;
}
}

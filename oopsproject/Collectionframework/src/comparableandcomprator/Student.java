package comparableandcomprator;

public class Student implements Comparable <Student> {
	private int sid;
	private String saname;
	private double salary;
	public int getSid() {
		return sid;
	}
	public void setSid(int sid) {
		this.sid = sid;
	}
	public String getSaname() {
		return saname;
	}
	public void setSaname(String saname) {
		this.saname = saname;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public Student(int sid, String saname, double salary) {
		super();
		this.sid = sid;
		this.saname = saname;
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "Student [sid=" + sid + ", saname=" + saname + ", salary=" + salary + "]";
	}
	@Override
	public int compareTo(Student o) {
		
		if(this.sid<o.sid) {
	return -1;
		}else if(this.sid==o.sid) {
			return 0;
		}else
			return 1;
	
	}
}


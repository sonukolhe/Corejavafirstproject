package Comparison;

public class Student {



	    int sid;
	    String sname;
	    int age;
	    double salary;

	    // Corrected constructor
	    public Student(int sid, String sname, int age, double salary) {
	        this.sid = sid;
	        this.sname = sname;
	        this.age = age;
	        this.salary = salary;
	    }

	    // Getter and setter methods for all fields
	    public int getSid() {
	        return sid;
	    }

	    public void setSid(int sid) {
	        this.sid = sid;
	    }

	    public String getSname() {
	        return sname;
	    }

	    public void setSname(String sname) {
	        this.sname = sname;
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

	    // toString method to display student information
	    @Override
	    public String toString() {
	        return "Student [sid=" + sid + ", sname=" + sname + ", age=" + age + ", salary=" + salary + "]";
	    }
	}




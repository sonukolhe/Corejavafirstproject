package Setterandgetter;

public class Student {

	private int id;//within class
private	String name;
private	String address;
private long contact;
private double marks;
private char grade;

public void Setid (int studentid) {
	id=studentid;
}


public int getid() {
	return id;
}
	public void Setname (String studentname) {
		name =studentname;
	}
	public  String getname() {
return name;
	}
	
	public void setaddress(String studentaddress) {
		address=studentaddress;
	}
	public  String getaddress() {
		return address;
	}
	public void setcontact (long studentcontact) {
		contact=studentcontact;	}
	
	public long getcontact() {
		return contact;
	}
	public void setmarks(double studentmarks) {
		marks=studentmarks;
	}
	public double getmark() {
		return marks;
	}
public void setgrade(char studentgrade) {
	grade=studentgrade;
}
public char getgrade() {
	return grade;
}
public static void main(String[] args) {
	Student Student=new Student();
	Student.Setid(12);
	Student.Setname("rahul");
	Student.setaddress("jalna");
	Student.setcontact(9623739481l);
	Student.setmarks(80.33);
	Student.setgrade('A');
	
	
	System.out.println(Student.getid());
	System.out.println(Student.getname());
	
	
	
	System.out.println(Student.getaddress());
	System.out.println(Student.getcontact());
	System.out.println(Student.getmark());
	System.out.println(Student.getgrade());
Student student2=new Student();

student2.Setname("abS");
student2.setaddress("jalna");
student2.setmarks(20.33);

student2.setcontact(3909738092l);
student2.Setid(12);
System.out.println(student2.getid()+""+student2.getaddress()+""+student2.getmark()+"" +student2.getname());

	Employee employee= new Employee();
	employee.setname("abc");
	employee.setid(45);
	employee.setsalary(10000000.00f);
	System.out.println(employee.getname());
System.out.println(employee.getid());
System.out.println(employee.getsalary());


	
	
	
}
}

	


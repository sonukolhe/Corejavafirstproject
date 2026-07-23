package Comparator;

public class Student {
	
	private int rollno;
	private String name;
	int marks;
	public Student(int rollno, String name, int marks, int age) {
		super();
		this.rollno = rollno;
		this.name = name;
		this.marks = marks;
		this.age = age;
	}
	int age;
	@Override
	public String toString() {
		return "Student [rollno=" + rollno + ", name=" + name + ", marks=" + marks + ", age=" + age + "]";
	}
	public Student(int rollno, String name, int age) {
		super();
		this.rollno = rollno;
		this.name = name;
		this.age = age;
	}

}

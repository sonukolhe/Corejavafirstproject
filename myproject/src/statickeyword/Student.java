package statickeyword;

public class Student {
	int rollno;
	String name;
	static String collegename="pccoe";
	static {
		System.out.println("static block");
	}
		public static void m1() {// static method;
			System.out.println("static method");
		}
		
		
	
	public static void main(String[] args) {
		Student s= new Student();
		s.rollno=20;
		s.name="abc";
		System.out.println(s.rollno+s.name+Student.collegename);	
		Student.m1();//it have method so it is call to object;
		

}
}
package finalkeyword;

public class student  extends employee{
	int  i =100;
	String s="sonu";
	byte b=120;
	boolean b1=true;
	String s1="pacd1235";
	@Override
	public void m1() {
		System.err.println("hello m2 method");
	}
	
	
		
	public void m2(){
		System.out.println("---student m2 method");
		
	}
	public static void main(String[] args) {
		System.out.println("child object");
		student s =new student();
	System.out.println(	s.empname);
System.out.println(		s.empid=10);
System.out.println(		s.empsalary);
System.out.println(		s.empworkigday);
s.m1();
s.m2();
System.out.println(s.i+s.s+s.s1+s.b+s.b1);
System.out.println("parent object");
employee e =new employee();
System.out.println(e.empaddres+e.empname+e.empid+e.empworkigday);
e.m1();
System.out.println("parent +childobject");
employee e1 =new student();
e1.m1();
System.out.println(e1.empsalary+e.empsalary);


	}

}

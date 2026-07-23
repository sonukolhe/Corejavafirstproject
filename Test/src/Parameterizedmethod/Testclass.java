package Parameterizedmethod;

 class Testclass {
 
	public void m1() {
		System.out.println("without parameter method");
	}	
public void m2(int i)	{
 System.out.println("single parameterized method");
 System.out.println(i);
	
	
}
public void m3(String s, double d) {
	System.out.println("two parameter method");
	System.out.println(s+""+d);
	
}
public void m4(boolean b,char c, int d)	{
	System.out.println("three parameter method");
	System.out.println(b+""+c+""+d);
	
}
public void m5(int a, int b, int c, int d) {
	System.out.println("four parameter method");
	System.out.println(a +""  +b+""+c+ ""+d);
	
}

public void m6(String s1, String s2) {
	System.out.println("m6 method test class");
	System.out.println(s1+"" +s2);
	
		
	}
	
public void displayEmployeeDetails (Employee){
	System.out.println(e.empid+""+.empname+""+e.empsalary);
}
	
		

	
		


	

	


	

public  void main(String[] args) {
	System.out.println("main method");
}
	Testclass t = new Testclass();
	t.m1();
	t.m2(20);
	t.m3("sonu",10.123)
	t.m4(true,'s',100);
	t.m5(1,2,3,4);

Employee emp =new Employee();
emp.empid=201;
emp.empname="raj";
emp.salary=45000.00f;

	  


	
}




 




package practice;

 class Testclass {

	public void m1() {
		System.out.println("without parametarized method");
		
		
	}
public void m2(int i) {
	System.out.println("single paramarized methhhod");
	System.out.println(i);
	
}
public void m3(String s,double d) {
	System.out.println("two parametarized method");
	System.out.println(s+ ""+d);
}
public void m4(boolean b, char c, int i) {
	System.out.println("three parameterized method");
	System.out.println(b+""+c+""+i);
}
public void m5 (int a,int b, int c ,int d) { 
	System.out.println("four parametarized method");
	System.out.println(a + "" + b+""+c +""+d);
	
}
public void m6 (String s1 , String s2) {
System.out.println("m6 method testclass");
System.out.println(s1+""+s2);

	
}

public static void main(String[] args) {	

System.out.println("main method");	

}




Testclass t=new Testclass();
t.m1();
t.m2(20);
t.m3("abc",10.123);
t.m4(true,'A',100);
t.m5(1,2,3,4);
t.m6("suraj","pqr");

}



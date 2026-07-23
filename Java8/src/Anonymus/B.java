package Anonymus;

public class B {
	
	public static void main(String[] args) {
		A a=new A() {

			@Override
			public void m1() {
System.out.println("Anonymous calss implementation of m1 method");				
			}

			@Override
			public void m2() {
System.out.println("Anonymous class implementation of m2 method");				
			}
			
		};
		a.m1();
		a.m2();
	}

}

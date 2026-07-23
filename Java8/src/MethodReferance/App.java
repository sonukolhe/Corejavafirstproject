package MethodReferance;

public class App {
	
	public static void main(String[] args) {
		System.out.println("static method call by refernce maethod");
		
		Functionaltest ft=A::m1;
		ft.show();
		System.out.println("for non static method");
		Functionaltest ft1 = new A ()::m2;
		ft1.show();// costructor also will call
		
	}
	

}

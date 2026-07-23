package mocktestscenario;

public class A {
	A(){
		System.out.println("this is constructor");
	}
	A (int i){
		System.out.println("parametarized constructor");
	}
	public void m1() {
		System.out.println("A method");
	}
	public static void main(String[] args) {		
		A a=new A();
		System.out.println("main method");
		a.m1();
	}
	

}

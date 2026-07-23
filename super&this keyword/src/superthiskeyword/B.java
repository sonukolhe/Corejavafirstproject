package superthiskeyword;

public class B {
	B(){
		this (20,50.123);
		System.out.println("default constructor");
	}
B(int i ,double b){
	this (true ,25000f);
	System.out.println("two parameter constructor");
}
B(boolean b , float f){
	this("abc");
	System.out.println("three parameter construcctor");
}
B(String s){
	
	System.out.println("single parameter constructor");
}
public	 void m1() {
		System.out.println("m1 memthod");
	}
			
}

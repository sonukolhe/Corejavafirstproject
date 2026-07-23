package staticblock;

public class A {
	{
	System.out.println("nonstatic block");
	
	}
	static {
		System.out.println("static block");
		
	}
	A(){
	System.out.println("default constructor");
	
	}
	public static void main(String[] args) {
		System.out.println("main method ");
	}
	A a=new A();

}

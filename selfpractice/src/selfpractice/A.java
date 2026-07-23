package selfpractice;
public class A {
static	int i=m1();
	static {
		System.out.println("static block");
		i=100;
	}
static	public int m1() {
		System.out.println("m1 method");
		return 10;
	}
	public static void main(String[] args) {
		System.out.println(i);
		A a=new A();
		a.m1();
	}
	}




















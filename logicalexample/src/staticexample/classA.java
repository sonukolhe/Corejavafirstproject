package staticexample;

public class classA {
	static int i= m1();
static {
	System.out.println("static block");
	i=100;
}
public static int m1() {
	
	return 10;
}
public static void main(String[] args) {
	System.out.println("main method");
	System.out.println(i);
}
}

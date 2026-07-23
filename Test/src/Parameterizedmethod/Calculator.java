package Parameterizedmethod;

public class Calculator {

public int addition(int i, int j) {
	int add = i+j;
	return add;
}
public int substraction(int a, int b) {
	int sub = a-b;
	return sub;
}
public int multiplication(int c, int d) {
	int multi=c*d;
	return multi;
}
	
	
public int devidation(int e, int f) {
int divide=e/f;
return divide;
}	
public static void main(String[] args) {
	Calculator calculator=new Calculator();
	int additions=calculator.addition(10,5);
	System.out.println("additions of two numberis:"+additions);
	int substraction=calculator.substraction(20,5);
	System.out.println("substractions of two nos is:"+substraction);
	int multiplication=calculator.multiplication(52,5);
	System.out.println("multilpications of two nos is :"+multiplication);
	int dividation=calculator.devidation(52,45);
	System.out.println("devidations of nos is:"+dividation);
	
}
}

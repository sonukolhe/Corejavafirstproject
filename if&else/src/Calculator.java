import java.util.Scanner;
public class Calculator {
public static void main(String[] args) {

Scanner s=new Scanner (System.in);
int n1 ,n2;
System.out.println("enter 2 numbers");
n1=s.nextInt();
n2=s.nextInt();
System.out.println("enter +for additio");
System.out.println("enter - for substraction");
System.out.println("entetr *for multiplication");
System.out.println("enter /for division");
char operator=s.next().charAt(0);
if (operator=='+') {
System.out.println(n1+n2);
}
else if (operator=='-') {
System.out.println(n1-n2);
}
else if (operator=='*') {
	System.out.println(n1*n2);
}
else if (operator=='/') {
	System.out.println(n1/n2);
}
else {
	System.out.println("end of calculator");
}
}












}
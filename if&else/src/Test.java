import java.util.Scanner;
public class Test {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);//it use take the values from specific location
	System.out.println("enter your age:-");
	int a=sc.nextInt();
	System.out.println("end");
	System.out.println("enter name:-");
	String s=sc.next();
	System.out.println(a+""+s);
	System.out.println("");
	System.out.println("enter the number:-");
	int n=sc.nextInt();
	if (n==1) {
		System.out.println("monday");
	}
	else if(n==2) {
		System.out.println("tuesday");
	}
	else if(n==3) {
		System.out.println("wed");
	}
	else {
		System.out.println("invalid i/p");
}
}
}

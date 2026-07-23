package staticblock;

public class student {
	static {
		System.out.println("student details");
	}
	
	student (){
		System.out.println("default constructor");
	}
	
public void m1() {
	System.out.println("m1 method");
	}
public static void main(String[] args) {
	System.out.println("main method");
	student s=new student();
	
}

}



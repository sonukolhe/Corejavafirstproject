package selfpractice;

public class Student {
static	int count=100;
	Student(){
		count++;
		System.out.println(count);
	}
	static {
	//System.out.println(count);	
	
	}
	
	

static	public void m1() {
	
		Student.m1();
		
	}
public static void main(String[] args) {
	Student s=new Student();
	Student s1 =new Student();
	Student s2=new Student();
	
}
	
	}
	



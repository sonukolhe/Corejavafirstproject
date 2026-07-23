package Arrayofexample;

public class University {
	public static void main(String[] args) {
		Collage c=new Collage();
		
	Student[]  arrayofstudent=c.addstudentdetails();
	for(Student s:arrayofstudent) {
	//	System.out.println(s);
		System.out.println(s.id+""+ s.name);
		
	}
		
	}

}

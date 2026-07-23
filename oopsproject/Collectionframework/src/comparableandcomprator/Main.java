package comparableandcomprator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
	public static void main(String[] args) {
		Student s=new Student(10,"ram",1000);
		Student s1=new Student(11,"sham",2000);
		Student s2=new Student(80,"sonu",5000);
		Student s3=new Student(145,"pankaj",500000);
		Student s4=new Student(19,"girish",90000);
		Student s5=new Student(16,"akshay",8000);
		
	List<Student> listofstudent=new ArrayList<Student>();
	
	Collections.addAll(listofstudent,s,s1,s2,s3,s4,s5);
	//id:ASC:1,22,78
	//comparable ,comparator
	System.out.println("----before sorting-----");
	for(Student student:listofstudent) {
		System.out.println(student);
		
	}
Collections.sort(listofstudent);
System.out.println("----After sorting------");
for(Student student:listofstudent) {
	System.out.println(student);
	
}
	
	
	
	
	
	
	}

}
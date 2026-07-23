package Setinterface;

import java.util.HashSet;
import java.util.Set;

public class Studentset {
	public static void main(String[] args) {
		Set<Student> studentlist=new HashSet<Student>()
;
		// object create using new keyword new hashcode will create thatswhy it print two time
		Student s=new Student(5,"ram");
		Student s1=new Student(6,"sham");
		Student s3=new Student(5,"ram");

		studentlist.add(s);
		studentlist.add(s1);
		studentlist.add(s3);
		System.out.println(s1.hashCode());
		System.out.println(s.hashCode());

		System.out.println(studentlist);
		
	}

}

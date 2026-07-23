package Comparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortStudent {

	public static void main(String[] args) {

		Student s = new Student(1, "pooja", 80, 30);
		Student s1 = new Student(2, "ram", 100, 17);
		Student s2 = new Student(3, "akshay", 80, 25);
		Student s3 = new Student(4, "sonu", 80, 45);
		Student s4 = new Student(5, "manoj", 52, 19);

		List<Student> liststu = new ArrayList<Student>();
		
		Collections.addAll(liststu, s, s1, s2, s3, s4);
		System.out.println("-----------------");
		System.out.println("before sorting");
		for(  Student stulist:liststu) {
			System.out.println(stulist);
			
		}
		

		//Collections.sort(liststu ,new Sortstudentbymarks());
		Collections.sort(liststu ,new Sortbymarksandage());


		
		System.out.println("===========================");
		System.out.println("After sorting");
		for(  Student stulist:liststu) {
			System.out.println(stulist);

		

	}
	}
}

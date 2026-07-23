package Comparison;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Studentmain {

	public static void main(String[] args) {
		// Creating multiple Student objects
		Student s1 = new Student(1, "Ram", 20, 50000.0);
		Student s2 = new Student(2, "Sham", 22, 45000.0);
		Student s3 = new Student(3, "Pooja", 19, 55000.0);
		Student s4 = new Student(4, "Ravi", 21, 47000.0);

		Student s5 = new Student(5, "sham", 20, 57000.0);

		// Storing the students in a list for easy management and iteration
		List<Student> students = new ArrayList<>();
		students.add(s1);
		students.add(s2);
		students.add(s3);
		students.add(s4);
		students.add(s5);

		// by using age sort all data
		students.stream().sorted(Comparator.comparing(Student::getAge)).forEach(System.out::println);
		System.out.println("--------------------------------");
// if age is duplicate comparing in salary
		students.stream().sorted(Comparator.comparing(Student::getAge).thenComparing(Student::getSalary))
				.forEach(System.out::println);
		System.out.println("-------------------------------------");
		Map<Student, Integer> map = new HashMap<Student, Integer>();
		map.put(new Student(1, "rahul", 20, 52000), 101);
		map.put(new Student(2, "Priya", 15, 60000), 102);
		map.put(new Student(3, "Amit", 25, 45000), 103);
		map.put(new Student(4, "Neha", 10, 70000), 104);
		map.put(new Student(5, "Raj", 5, 55000), 105);
		map.put(new Student(6, "Sonia", 4, 65000), 106);
//for only print key and sorting on age

		map.entrySet().stream().map(n -> n.getKey()).sorted(Comparator.comparing(Student::getAge).reversed())
				.forEach(System.out::println);

	}

}

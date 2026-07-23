package Logicalprogram;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import Comparison.Student;

public class Example1 {

	public static void main(String[] args) {
		Student s1 = new Student(1, "Ram", 20, 50000.0);
		Student s2 = new Student(2, "Sham", 22, 45000.0);
		Student s3 = new Student(3, "Pooja", 19, 55000.0);
		Student s4 = new Student(4, "Ravi", 21, 47000.0);

		Student s5 = new Student(5, "sham", 20, 57000.0);
		List<Student> students = new ArrayList<>();
		students.add(s1);
		students.add(s2);
		students.add(s3);
		students.add(s4);
		students.add(s5);

		// if we want to output in the format of array

		Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8).stream().filter(n -> n % 2 == 0).toArray();
		// we want to convert into list again after itreating
		List<Integer> list = Arrays.asList(5, 6, 7, 8, 10, 12, 15).stream().map(n -> n * n)
				.collect(Collectors.toList());
		System.out.println(list);

		Map<Boolean, List<Integer>> partitionlist = Arrays.asList(20, 40, 90, 12, 5, 7).stream()
				.collect(Collectors.partitioningBy(n -> n % 2 == 0));
		System.out.println(partitionlist);
// <20 age diffrent partition and >20 diffrent partition
		// list.stream() .collect(Collectors.partitioningBy(person -> person.getAge() >
		// 20));
		// two string anngram hai ye nahi check
		String str = "apple";
		String str1 = "plpeAr";
		String sortedlist = Arrays.asList(str.split("")).stream().map(String::toUpperCase)
				.sorted(Comparator.naturalOrder()).collect(Collectors.joining(""));

		String sortedlist1 = Arrays.asList(str1.split("")).stream().map(String::toUpperCase)
				.sorted(Comparator.naturalOrder()).collect(Collectors.joining(""));
		System.out.println(sortedlist);
		System.out.println(sortedlist1);
		    
if (sortedlist.equals(sortedlist1)&& sortedlist1.length()==sortedlist1.length()) {
	System.out.println("Annagram");
}else
	System.out.println("not anngram");


	}

}

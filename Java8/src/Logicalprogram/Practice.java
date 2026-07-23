package Logicalprogram;

import java.security.Identity;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Practice {
	public static void main(String[] args) {

		List<Employee> liemp = Arrays.asList(new Employee(10, "rahul", 20, 200000, "Dev"),
				new Employee(11, "pooja", 25, 50000), new Employee(9, "sham", 18, 80000, "tester"),
				new Employee(5, "karan", 21, 50000, "analyst"));

//		System.out.println(liemp.stream().collect(Collectors.partitioningBy(n -> n.getAge() <= 20)));
//// it give group of data of age means how many have employee of particular age
//		Map<String, Long> collect = liemp.stream()
//				.collect(Collectors.groupingBy(Employee::getDept, Collectors.counting()));
//		System.out.println(collect);
//		
		// logical of grouping by
		// i want to count ecach an every element of this string
		String str = "Hello  exponent  java";
		String newstr = str.replaceAll(" ", "").toLowerCase();
		System.out.println(newstr);

		Map<String, Long> eachcharcount = Arrays.stream(newstr.split(""))
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		System.out.println(eachcharcount);
	}

}

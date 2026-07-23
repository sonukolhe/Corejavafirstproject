package Mapmethod;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Employeemain {

	public static void main(String[] args) {
		List<Employee> liemp = Arrays.asList(new Employee("ram", 10, 80000, 52), new Employee("sham", 2, 25000, 18),
				new Employee("pooja", 3, 40000, 80));

		liemp.stream().filter(n -> n.getSalary() <= 50000).map(n -> n.getEmpname())
				.map(n -> new StringBuilder(n).reverse()).forEach(System.out::println);
// reverse 
		String str = "java programing language expo";
		String reverse = Arrays.stream(str.split(" ")).map(n -> new StringBuilder(n).reverse())
				.collect(Collectors.joining(" "));
		System.out.println(reverse);
	}

}

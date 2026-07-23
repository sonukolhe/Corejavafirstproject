package MethodReferance;

import java.util.Arrays;
import java.util.List;

public class Example3 {

	public static void main(String[] args) {
		List<String> listofstring = Arrays.asList("22", "44", "555");
		// lambda expression
		listofstring.forEach(s -> System.out.println(s));
		// method referance
		System.out.println("using method referance");
		listofstring.forEach(System.out::println);

	}

}

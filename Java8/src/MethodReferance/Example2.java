package MethodReferance;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class Example2 {
	public static void main(String[] args) {
		// using lambda expression
		List<String> listofstring = Arrays.asList("123", "456", "678");
		Function<String, Integer> ft = (String t) -> Integer.parseInt(t);
		for (String eachvalue : listofstring) {
			System.out.println(ft.apply(eachvalue));

		}
		
		System.out.println("using method reference");
		Function<String, Integer> ft1 = Integer::parseInt;
		for (String eachvalue : listofstring) {
			System.out.println(ft1.apply(eachvalue));
		}

	}

}

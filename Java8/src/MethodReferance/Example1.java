package MethodReferance;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class Example1 {
	public static void main(String[] args) {

		List<String> listofString = Arrays.asList("sham ", "ram", "pooja");
		// using lambda expression
		Function<String, String> ft = (String s) -> s.toUpperCase();
		for (String eachvalue : listofString) {
			System.out.println(ft.apply(eachvalue));
		}
		System.out.println("==============================");
		// using method referance
		Function<String, String> ft1 = String::toUpperCase;
		for (String eachvalue : listofString) {

			System.out.println(ft1.apply(eachvalue));

		}
	}

}

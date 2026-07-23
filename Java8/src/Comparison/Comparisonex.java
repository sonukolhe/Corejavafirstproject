package Comparison;

import java.util.Arrays;
import java.util.Comparator;

public class Comparisonex {

	public static void main(String[] args) {

		Arrays.asList(4, 5, 6, 10, 22, 80, 10).stream().distinct().sorted().forEach(System.out::println);
		;
		System.out.println("----desending order-------");
// if we want to sorting in custom order;
		Arrays.asList(4, 5, 6, 10, 22, 80, 10).stream().distinct().sorted(Comparator.reverseOrder()).forEach(System.out::println);

		
	}

}

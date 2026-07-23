package Mapmethod;

import java.util.Arrays;
import java.util.List;

public class Mapexample {

	public static void main(String[] args) {
		int a[] = { 44, 55, 8, 1 };
// to find min num
		System.out.println(Arrays.stream(a).min().getAsInt());
		// to find max no
		System.out.println(Arrays.stream(a).max().getAsInt());
		// to find average
		System.out.println(Arrays.stream(a).average());
		// to find sum
		System.out.println(Arrays.stream(a).sum());
		System.out.println("-----------------");

		// to find square each elemet
		List<Integer> aslist = Arrays.asList(4, 8, 9, 10);
		aslist.stream().map(n -> n * n).forEach(System.out::println);
		List<String> aslist2 = Arrays.asList("ram", "sham", "pooja", "amol", "rutuja");
		// we want to name upercase from strat r name
		aslist2.stream().filter(n -> n.startsWith("r")).map(n -> n.toUpperCase()).forEach(System.out::println)
		;
	}

}

package Primenofind;

import java.util.Arrays;
import java.util.stream.Collectors;

public class Primenumber {

	public static void main(String[] args) {

		int n = 123;
		String[] split = String.valueOf(n).split("");
		// Arrays.stream(split).collect(Collectors.summarizingInt(Integer::parseInt)).getSum();
		// to find sum no
		System.out.println(Arrays.stream(split).collect(Collectors.summarizingInt(Integer::parseInt)).getSum());
	}

}

package StreamAPImethod;

import java.util.Arrays;

public class Example1 {
	public static void main(String[] args) {

		int a[] = { 1, 2, 3, 4, 5, 6 };
// its terminal operation
		Arrays.asList(a).stream().forEach(System.out::println);
		//intermediate operion find for even no 
		// distinct method if double element asle tr only uniqu print karte
		Arrays.asList(10,12,13,14,16,10,10).stream().filter(n->n%2==0).distinct().
		forEach(System.out::println);;

	}
}

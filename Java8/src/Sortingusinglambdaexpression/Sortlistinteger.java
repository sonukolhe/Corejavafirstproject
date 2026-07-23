package Sortingusinglambdaexpression;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Sortlistinteger {
	public static void main(String[] args) {
		List<Integer> list = new ArrayList<Integer>();
		list.add(20);
		list.add(80);
		list.add(10);
		// sorting using lambda expression

		Collections.sort(list, (o1, o2) -> {
			if (o1 > o2) {
				return 1;

			} else if (o1 < o2) {
				return -1;
			}
			return 0;
		});
		System.out.println(list);
	}
}

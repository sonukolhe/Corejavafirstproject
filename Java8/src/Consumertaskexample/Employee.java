package Consumertaskexample;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class Employee {
	public static void main(String[] args) {

		List<String> emplist = new ArrayList<String>();
		emplist.add("pooja");
		emplist.add("sham");
		emplist.add("rurtuja");
		// convert uppercase using lambda expression
		Consumer<String> cn = (n) -> System.out.println(n.toUpperCase());
		for (String names : emplist) {
			cn.accept(names);
		}
	}

}

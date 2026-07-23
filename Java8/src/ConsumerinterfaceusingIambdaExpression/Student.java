package ConsumerinterfaceusingIambdaExpression;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class Student implements Consumer<String> {

	@Override
	public void accept(String t) {

	}

	public static void main(String[] args) {

//		Consumer c = (n) -> System.out.println(n);
//		c.accept("hello");
		List<Integer> lisintegers = Arrays.asList(1, 2, 3, 48, 20);
		Consumer<Integer> cn = (n) -> System.out.println("squre is " + (n * n));
		for (Integer eachvalue : lisintegers) {
			cn.accept(eachvalue);
		}
	}

}

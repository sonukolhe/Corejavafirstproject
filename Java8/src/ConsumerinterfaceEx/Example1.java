package ConsumerinterfaceEx;

import java.util.function.Consumer;

public class Example1 implements Consumer<String> {

	@Override	public void accept(String t) {
		System.out.println(t);

	}

	public static void main(String[] args) {
		Consumer c = new Example1();
		c.accept("hello");

	}
	
	
}

package Functionalinterface;

public class Test {
	public static void main(String[] args) {

		// lambda Expression -> only one abstarct method ->functional interface
		A a = (i, j) -> System.out.println(i * j);
		a.m1(4, 6);
	}

}

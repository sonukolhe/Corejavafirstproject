
class Logicaloperator {

	public static void andOperator() {

		float marks = 80.33f;
		if (marks >= 80 && marks <= 90) {
			System.out.println("A grade");// if block will execute
		} else {
			System.out.println("B grade");

		}

	}

	public static void orOperator() {

		int marks = 85;
		if (marks >= 90 || marks <= 80) {
			System.out.println("A grade");
		} else {
			System.out.println("B+ grade");
		}

	}

	public static void notOperator() {
		float percentage = 90;
		if (!(percentage >= 95)) {// condition false if should be execute
			System.out.println("A grade");
		} else {
			System.out.println("b garde");
		}

	}

	public static void main(String[] args) {
		Logicaloperator.andOperator();
		Logicaloperator.orOperator();
		Logicaloperator.notOperator();

	}

}

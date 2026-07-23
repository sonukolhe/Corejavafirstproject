
public class Ladder {
	public static void CalculateGrade() {
		int marks =90 ;
		if (marks >= 91&& marks<=100) {
			System.out.println("A+ grade");// a+ will print
		} else if (marks >= 80 && marks<=90) {
			System.out.println("A grade");
		} else if (marks >= 70) {
			System.out.println(" B+");
		} else if (marks > 60) {
			System.out.println("B");
		} else if (marks > 50) {
			System.out.println("c+");

		} else {
			System.out.println("fail");
		}

	}

	public static void main(String[] args) {
		Ladder.CalculateGrade();
	}

}

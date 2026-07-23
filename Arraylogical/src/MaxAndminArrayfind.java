
public class MaxAndminArrayfind {

	public static void main(String[] args) {
		int a[] = { 52, 20, 6, 10 };
		int max = a[0];
		for (int i = 0; i < a.length; i++) {

			if (max < a[i]) {
				max = a[i];
			}
		}
System.out.println("Max value "+max);
	}

}

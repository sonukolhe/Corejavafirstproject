
public class ArrayEqualornot {
	public static void main(String[] args) {
		int a[] = { 5, 8, 9,  10};
		int b[] = { 41, 14, 52 };

		int count = 0;

		if (a.length == b.length) {
			for (int i = 0; i < a.length; i++) {

				if (a[i] == b[i]) {

					count++;

				}
			}
			// element match or not 
			if (count == a.length) {
				System.out.println("Arrays are Equal");
			} else {
				System.out.println("Arrays are not equal");
				
			}
// extra else beacuse length is not same thatswhy 
		}else {
			System.out.println("Arrays are not equal ");
		}

	}

}

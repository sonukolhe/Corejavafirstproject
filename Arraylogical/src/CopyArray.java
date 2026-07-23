
public class CopyArray {
	public static void main(String[] args) {
		int a[] = { 12, 45, 20, 5 };
		int b[] = new int[a.length];

		if (a.length == b.length) {

			for (int i = 0; i < a.length; i++) {
				// copy array 
				b[i]=a[i];
			}

			}
		for (int i=0;i<b.length;i++) {
			// out will be print array as A array
			System.out.println(b[i]);
			
		}

		}

	}



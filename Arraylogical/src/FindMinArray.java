
public class FindMinArray {

	public static void main(String[] args) {
		int a[] = { 52, 20, 6, 10 };
		int min = a[0];// intially min 52;
		for (int i = 0; i < a.length; i++) {

			if (min > a[i]) {
				min = a[i];
			}
		}
		System.out.println("Min value " + min);
	}
}
// i=0-->a[0]=52 fals52>52 ->
//i=1-->a[1]=20 52>20; true
//i=2 -->[2]=20>6; true
// i=3-->[3]=6>10 false
// so min updated value is 6 thatswhy 
// min=a[i];


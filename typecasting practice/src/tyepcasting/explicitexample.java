package tyepcasting;

public class explicitexample {
	public static void main(String[] args) {
		int i = 2000;
		double d = (int) i;
		double d1 = 123.000;
		short s = 20;
		float f = (short) s;
		long l = 9309739481l;
		double b = (long) l;
		System.out.println(i);
		System.out.println(d);
		System.out.println(f);
		System.out.println(s);
	}
}
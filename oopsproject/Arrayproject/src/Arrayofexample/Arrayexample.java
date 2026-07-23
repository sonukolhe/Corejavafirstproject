package Arrayofexample;

public class Arrayexample {
	public static void main(String[] args) {
		int[] arrayofint=new int[5];
		arrayofint[0]=10;
		arrayofint[1]=15;
		arrayofint[2]=20;
		arrayofint[3]=25;
		arrayofint[4]=30;
		
		System.out.println(arrayofint.length);
		int i=arrayofint[3];
		System.out.println(i);
		int i1 =arrayofint[0];
		for( int s:arrayofint) {
			System.out.println(s);
			System.out.println(arrayofint[4]);
		}
		
		
	}

}

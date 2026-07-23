import java.util.Scanner;

public class  ArrayaddAndDisplay{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a[]=new int[5];
		for (int i=0;i<a.length;i++) {
		System.out.println("Enter Elements");
		// we add value here 
		a[i]=sc.nextInt();
		}
		for(int j=0;j<a.length;j++) {
			// display value
			System.out.println(a[j]);
			
		}
	}

}

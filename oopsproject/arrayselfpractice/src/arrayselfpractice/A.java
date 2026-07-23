package arrayselfpractice;
 
public class A {
	public static void main(String[] args) {
		int[]a= {12,13,20,0,5};//declaring intializing an array of ints
		int[]b=new int[a.length];//declaring and instantiating another array of ints with same length
		for(int i=0; i<a.length; i++) {
		b[i]=a[i];
		a[2]=52;//changing value of 3rd element in array a
		System.out.println(b[2]);//value of 3rd element in array b will not change
	//	b[4]=100;//changing value 5th element array in b
	//	System.out.println(a[4]);//value of 5th element in array a will not change
		
		
	}
	

}
}
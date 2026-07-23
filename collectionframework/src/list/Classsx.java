package list;
import java.util.ArrayList;
import java.util.List;


public class Classsx {
	public static void main(String[] args) {
		List al=new ArrayList();
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		al.add("abc");
		al.add('c');
		al.add(null);
		al.add(20);
		al.add(null);
		al.add(10.123);
		System.out.println(al);
		System.out.println(al.get(1));//predefined
		System.out.println(al.get(2));
		System.out.println(al.isEmpty());
		System.out.println(al.size());
		System.out.println(al.contains(1));//true ,false
		System.out.println(al.remove(2));
		
	}


}

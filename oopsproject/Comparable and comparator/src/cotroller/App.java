package cotroller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class App {
	public static void main(String[] args) {
		List<Integer> list= new ArrayList<Integer>();
		list.add(12)
		;
		list.add(200);
		list.add(55);
		list.add(50);
		System.out.println("before---sortig");
		System.out.println(list);
		System.out.println("After sorting");
		Collections.sort(list);
		System.out.println(list);
	}

}

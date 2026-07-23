package Setinterface;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class DemoSet {
	public static void main(String[] args) {
		Set<Integer> list= new LinkedHashSet<Integer>();
		list.add(20);
		list.add(52);
		list.add(80);
		list.add(52);
		list.add(null);
		list.add(null);
		System.out.println(list);
		
		
	}

}

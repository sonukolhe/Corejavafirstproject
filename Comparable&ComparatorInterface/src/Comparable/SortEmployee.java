package Comparable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortEmployee {
	public static void main(String[] args) {
		Employee e = new Employee(2, "sham", 20000);
		
		Employee e1 = new Employee(1, "vivek", 30000);
		
		Employee e2 = new Employee(10, "sham", 550000);
		Employee e3 = new Employee(12, "rutuja", 400000);
		Employee e4 = new Employee(15, "nikita", 50000);
		Employee e5 = new Employee(8, "rahul", 600000);
		 
		List<Employee> list=new ArrayList<Employee>();
		Collections.addAll(list, e,e1,e2,e3,e4,e5);
		
		System.out.println("--list before sorting logic ---");
		for( Employee emp:list) {
			System.out.println(emp);
		}
		Collections.sort(list);
		System.out.println("list After sorting logic");
		for( Employee emp:list) {
			System.out.println(emp);
		}
		

	}

}

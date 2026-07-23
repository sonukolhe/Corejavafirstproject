package predicateinterfaceex;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class Employee {

	public static void main(String[] args) {
		
		List<Integer> listofintegers = Arrays.asList(21,1,82,45);
		
		Predicate<Integer> pr=(n) -> n<20;
		
		for(Integer eachvalue:listofintegers) {
			
		if(	pr.test(eachvalue)){
			System.out.println(eachvalue);
			
		}
			
		}
		
	}

}

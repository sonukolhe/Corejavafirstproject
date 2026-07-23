package StreamAPImethod;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Employeemain {
	public static void main(String[] args) {
		Employeemanagement emp = new Employeemanagement(10, "raham ", 85000);
		Employeemanagement emp1 = new Employeemanagement(13, "sham ", 35000);
		Employeemanagement emp2 = new Employeemanagement(11, "soham ", 25000);
		// tax eligible list 50kmore should be print

		List<Employeemanagement> employes = new ArrayList<Employeemanagement>();

		employes.add(emp);
		employes.add(emp1);
		employes.add(emp2);

		// Filter and print employees with salary >= 50,000
		employes.stream().filter(n -> n.getSalary() >= 50000).forEach(System.out::println);
		// id equalsto 10
		employes.stream().filter(n -> n.getEid() == 10).forEach(System.out::println);

		Map<Integer, String> map = new HashMap<Integer, String>();
		map.put(10, "abc");
		
		map.put(202, "pqr");
		map.put(520, "xyz");

		// we want to only keys

		Set<Integer> keyset = map.keySet();
		keyset.stream().forEach(System.out::println);

	}

}

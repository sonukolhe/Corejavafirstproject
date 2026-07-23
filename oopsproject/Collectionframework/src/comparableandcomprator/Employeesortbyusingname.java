package comparableandcomprator;

import java.util.Comparator;

public class Employeesortbyusingname implements Comparator<Employee> {

	@Override
	public int compare(Employee o1, Employee o2) {
		// string :main :String :valueof;
		// compareTo();: String string 1 0 -1;
		
		return o1.getEname().compareTo(o2.getEname());
		
	}
	

}

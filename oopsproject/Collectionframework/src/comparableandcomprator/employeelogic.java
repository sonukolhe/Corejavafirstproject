package comparableandcomprator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class employeelogic {
	public static void main(String[] args) {
		Employee e=new Employee(10,"sam",20000);
		Employee e1=new Employee (9,"pranjal",8000);
		Employee e2=new Employee(20,"zaid",4500);
		
		List<Employee> listofemp=new ArrayList<Employee>();
		
		Collections.addAll(listofemp, e,e1,e2);
		
		System.out.println("----before sorting----");
		for(Employee emp:listofemp) {
			System.out.println(emp);
		}
Collections.sort(listofemp,new EmployeesortbyusingID() );
System.out.println("----After sorting----");
for (Employee employee:listofemp) {
	System.out.println(employee);
}
Collections.sort(listofemp, new Employeesortbyusingname());
for (Employee employee:listofemp) {
	System.out.println(employee);
}

	}

}

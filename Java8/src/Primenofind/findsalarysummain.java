package Primenofind;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class findsalarysummain {
	public static void main(String[] args) {
		findsalarysum fs = new findsalarysum();
		findsalarysum fs1 = new findsalarysum();
		findsalarysum fs2= new findsalarysum();

		fs.setSalary(20000);
		fs1.setSalary(50000);
		fs2.setSalary(75000);
		List<findsalarysum> slarylist = new ArrayList<findsalarysum>();
		slarylist.add(fs);
		slarylist.add(fs1);
		slarylist.add(fs2);
		
		double sum = slarylist.stream().collect(Collectors.summarizingDouble(f -> f.getSalary())).getSum();
		System.out.println("sum is:" + sum);
		
		// to find max salary;
	double maxsalary=	slarylist.stream().collect(Collectors.summarizingDouble(findsalarysum::getSalary)).getMax();
	System.out.println("maximum salary is:"+maxsalary);

	}

}

package Comparator;

import java.util.Comparator;

import Comparable.Employee;

public class Sortstudentbymarks implements Comparator<Student> {

	@Override
	public int compare(Student o1, Student o2) {
		if (o1.marks > o2.marks) {
			return 1;

		} else if (o1.marks < o2.marks) {
			return -1;
		} else {
			return 0;

		}

	}

}

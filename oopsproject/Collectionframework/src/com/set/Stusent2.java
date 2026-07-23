package com.set;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class Stusent2 {
	public static void main(String[] args) {
		Student s= new Student(101,"abc");
		Student s1=new Student (101,"abc");
		//custom obj
		//primitive datatype
		Set<Student> setofStudent=new  HashSet<Student>();
		setofStudent.add(s);
		setofStudent.add(s1);
		System.out.println("......iterato interface..........");
		Iterator<Student> itr=setofStudent.iterator();
		while (itr.hasNext()) {
			Student S =itr.next();
			System.out.println(S.id+""+s.name);
		}
		System.out.println(".......using for each ......");
		for(Student s2:setofStudent) {
			System.out.println(s.id+""+s.name);
		}
		
		
	}

}

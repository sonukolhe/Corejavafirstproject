package com.set;

import java.util.Objects;

public class Student {
	public Student(int id, String name) {
		super();
		this.id=id;
		this.name=name;
	}
	int id;
	String name;
	@Override
	public int hashCode() {
		return Objects.hash(id,name);
	}
	@Override
	public boolean equals(Object obj) {
		if(this==obj)
			return true;
			if(obj==null)
				return false;
			if(getClass()!=obj.getClass())
				return false;
			Student other=(Student)obj;
			return id==other.id&&Objects.equals(name, other.name);
			
			//object compare 
			//equals and hashcode:contarct
}
}
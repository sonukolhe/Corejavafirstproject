package com.expo.serviceIMPLclassmanagmentsystemm;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

import classmanagementsysstem.*;

import com.expo.service.Serviceclassmanagmentsystem;

public class serviceIMPLCMS  implements Serviceclassmanagmentsystem {
List<Course> clist=new ArrayList<Course>();
List<Faculty> Flist=new ArrayList<Faculty>();
List <Batch> blist=new ArrayList<Batch>();
List<Student>slist=new ArrayList<Student>();

	
	@Override
	public void addcourse() {
		Scanner s=new Scanner (System.in);
		System.out.println("How many course you want to add:-");
		int cnt=s.nextInt();
		for(int i=1; i<=cnt;i++) {
			Course c=new Course();
			System.out.println("Enter the course id:-");
			c.setCid(s.nextInt());
			System.out.println("Enter the Course name:-");
			c.setCname(s.next());
			clist.add(c);
			System.out.println("course Succesfully Added");
			
		}
	
		
	}

	@Override
	public void Displaycourse() {
		Scanner s=new Scanner (System.in);
		System.out.println("Enter the course id");
		int cid=s.nextInt();
		for (Course cs:clist ) {
			if (cs.getCid()==cid) {
			System.out.println(cs);	
			}
		}

		
	}

	@Override
	public void Addfaculty() {
		
	}

	@Override
	public void Displayfaculty() {
		
	}

	@Override
	public void Addbatch() {
		
	}

	@Override
	public void Displaybatch() {
		
	}

	@Override
	public void Addstudent() {
		
	}

	@Override
	public void Displaystudent() {
		
	}

	@Override
	public void updatefunction() {
		
	}

	@Override
	public void deletefunction() {
		
	}

}

package Listexample;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.xml.bind.Marshaller.Listener;

public class Alluniversity {
	public List<List<String>> Adduniversiry() {
		List<String> puneuniversity = new ArrayList<String>();
		puneuniversity.add("Bcom");
		puneuniversity.add("Bsc");
		puneuniversity.add("B.A");

		List<String> BamuUniversity = new ArrayList<String>();
		BamuUniversity.add("B.E");
		BamuUniversity.add("B.C.A");
		BamuUniversity.add("Bcs");
		List<String> shivajiuniversity = new ArrayList<String>();
		shivajiuniversity.add("B.pharm");
		shivajiuniversity.add("B.tech");
		shivajiuniversity.add("D.pharm");

		List<List<String>> maharashtrauniversity = new ArrayList<List<String>>();
		maharashtrauniversity.add(shivajiuniversity);
		maharashtrauniversity.add(BamuUniversity);
		maharashtrauniversity.add(puneuniversity);
		return maharashtrauniversity;
	}

	public static void main(String[] args) {
		Alluniversity a = new Alluniversity();
		List<List<String>> maharashtrauniversity = a.Adduniversiry();
		System.out.println(maharashtrauniversity);
		System.out.println("using iterator ");
		Iterator<List<String>> itr = maharashtrauniversity.iterator();
		while (itr.hasNext()) {
			List<String> universityname = itr.next();
			 System.out.println(universityname);
			Iterator<String> itr1 = universityname.iterator();
			while (itr1.hasNext()) {
				String coursename = itr1.next();
				System.out.println(coursename);
			}
		}
		System.out.println("using for each loop");
		for (List<String> universityname : maharashtrauniversity) {

			for (String cname : universityname) {
				System.out.println(cname);
			}
		}

	}

}

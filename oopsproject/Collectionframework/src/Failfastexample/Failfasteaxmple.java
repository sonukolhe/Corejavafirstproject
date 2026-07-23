package Failfastexample;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Failfasteaxmple {
	public static void main(String[] args) {
		List<Integer> al=new ArrayList<Integer>();
		al.add(50);
		al.add(501);
		al.add(78);
		al.add(45);
Iterator <Integer>	itr =al.iterator();
while(itr.hasNext()) {
	System.out.println(itr.next());
}
System.out.println("-----fail safe---");
// jdk 1.5
// copyonwriteArraylist<e>
// copyonwriteArrayset<e>
// copyonwriteHashMap<k,v>
CopyOnWriteArrayList<Integer> al2=new CopyOnWriteArrayList<Integer>();
		al2.add(111);
		al2.add(5555);
		al2.add(22222);
Iterator<Integer>		itr1 =al2.iterator();
while(itr1.hasNext()) {
	//al2.add(25);	
	int i=itr1.next();
	al2.add(200);
	System.out.println(i);
	System.out.println(al2);
}
		
	}

}

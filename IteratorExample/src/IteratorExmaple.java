import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class IteratorExmaple {
	
	



	    public static void main(String[] args) {
	        List<String> fruits = new ArrayList<>();
	        fruits.add("Apple");
	        fruits.add("Banana");
	        fruits.add("Mango");

	        // Using Iterator (forward only)
	        System.out.println("Using Iterator:");
	        Iterator<String> it = fruits.iterator();
	        while (it.hasNext()) {
	            System.out.println(it.next());
	        }

	        // Using ListIterator (forward and backward)
	        System.out.println("\nUsing ListIterator:");
	        ListIterator<String> listIt = fruits.listIterator();

	        // Forward direction
	        while (listIt.hasNext()) {
	            System.out.println("Forward: " + listIt.next());
	        }

	        // Backward direction
	        while (listIt.hasPrevious()) {
	            System.out.println("Backward: " + listIt.previous());
	        }
	    }
	}




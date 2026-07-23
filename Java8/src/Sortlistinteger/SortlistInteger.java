package Sortlistinteger;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SortlistInteger {
	public static void main(String[] args) {

		List<Integer> list = new ArrayList<Integer>();

		list.add(20);
		list.add(80);
		list.add(802);
		list.add(5);
		// sorting using Anonymous class * comparator interface
//		Collections.sort(list, new Comparator<Integer>() {
//
//			@Override
//			public int compare(Integer o1, Integer o2) {
//				if (o1 > o2) {
//					return 1;
//				} else if (o1 < o2) {
//					return -1;
//				}
//				return 0;
//			}
//		});
//		System.out.println(list);// asending order will print 5,20,80,802
//	}
		//------------------
		// using lambda expression
		Collections.sort(list, (o1, o2) -> {
		    if (o1 > o2) {
		        return -1;
		    } else if (o1 < o2) {
		        return 1;
		    }
		    return 0;
		});
		System.out.println(list);//dessending order will print

	}
			
		}


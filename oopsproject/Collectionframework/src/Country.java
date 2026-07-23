import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Country {
	public Map<String, List<String>> addcountry() {
		List<String> maharashtra = new ArrayList<String>();
		maharashtra.add("pune");
		maharashtra.add("jalna");
		maharashtra.add("mumbai");
		List<String> gujarat = new ArrayList<String>();
		gujarat.add("surat");
		gujarat.add("vapi");
		gujarat.add("gandhinagar");
		// india : map
		// k-v

		Map<String, List<String>> india = new HashMap<String, List<String>>();
		india.put("MAHARASHTRA", maharashtra);
		india.put("GUJRAT", gujarat);
		return india;

	}

	public static void main(String[] args) {
		Country c = new Country();
		Map<String, List<String>> india = c.addcountry();

		System.out.println(india);
		// key set
		Set<String> set = india.keySet();
		System.out.println(set);
		Iterator<String> itr = set.iterator();
		while (itr.hasNext()) {
			String stateName = itr.next();
			System.out.println(stateName);
			List<String> statelist = india.get(stateName);
		//	System.out.println(statelist);
			Iterator<String> itr1 = statelist.iterator();
			while (itr1.hasNext()) {
				String cityname = itr1.next();
				System.out.println(cityname);
			}
			}
			System.out.println("----for each loop------");
			for (String statelist1 : set) {
				System.out.println(statelist1);
				List<String> statelist2 = india.get(statelist1);
				for (String cityname1 : statelist2) {
					System.out.println(cityname1);
				

			}

		}

	}
	}


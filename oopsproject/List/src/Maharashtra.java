import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Maharashtra {

	public List<List<String>> adddistrict() {

		List<String> pune = new ArrayList<String>();
		pune.add("akurdi");
		pune.add("pcmc");
		pune.add("shivajinagr");

		List<String> jalna = new ArrayList<String>();
		jalna.add("gurupimpr");
		jalna.add("hivardi");
		jalna.add("viregao");

		List<List<String>> maharashtra = new ArrayList<List<String>>();
		maharashtra.add(pune);
		maharashtra.add(jalna);

		return maharashtra;

	}

	public static void main(String[] args) {
		Maharashtra mr = new Maharashtra();

		List<List<String>> maharashtra = mr.adddistrict();
		System.out.println(maharashtra);

		System.out.println("----using Iterator interface");

		Iterator<List<String>> itr = maharashtra.iterator();

		while (itr.hasNext()) {
			List<String> city = itr.next();
			System.out.println(city);

			Iterator<String> itr1 = city.iterator();
			while (itr1.hasNext()) {
				String names = itr1.next();
				System.out.println(names);
				

				System.out.println("for each loop ");
				
				for (List<String> citys : maharashtra) {
					
					for (String ct : citys) {
						System.out.println(ct);
					}
				}
			}
		}

	}

}

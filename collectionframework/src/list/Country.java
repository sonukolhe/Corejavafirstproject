package list;



	import java.util.ArrayList;
	import java.util.Iterator;
	import java.util.List;

	public class Country {

		public List<List<String>> addCountry() {

			List<String> maharashtra = new ArrayList<String>();
			maharashtra.add("Pune");
			maharashtra.add("Mumbai");
			maharashtra.add("Nagpur");

			List<String> gujarat = new ArrayList<String>();
			gujarat.add("SUrat");
			gujarat.add("Vapi");
			gujarat.add("Gandhinagar");

			List<List<String>> india = new ArrayList<List<String>>();
			india.add(maharashtra);
			india.add(gujarat);

			return india;

		}

		public static void main(String[] args) {

			Country country = new Country();
			List<List<String>> india = country.addCountry();
			System.out.println(india);
			System.out.println("-----using iterator interface-----");
			Iterator<List<String>> itr = india.iterator();
			while(itr.hasNext())
			{
				List<String> stateList = itr.next();
				System.out.println(stateList);
				Iterator<String> itr2 = stateList.iterator();
				while(itr2.hasNext())
				{
					String cityName = itr2.next();
					System.out.println(cityName);
				}
			}
			
			System.out.println("-------for each loop----------");
			for(List<String> stateLists :india)
			{
				for(String cityName :stateLists)
				{
					System.out.println(cityName);
				}
			}
		}
		

	}


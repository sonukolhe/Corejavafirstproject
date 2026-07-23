import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import map.Mainclass;

public class world {
	public Map<String,Map<String,List<String>>>getCountry(){
		List<String> maharashtra =new ArrayList<String>();
		maharashtra.add("pune");
		maharashtra.add("mumbai");
		maharashtra.add("jalna");
		List<String> gujrat =new ArrayList<String>();
		gujrat.add("surat");
		gujrat.add("vapi");
		gujrat.add("gandhinagr");
		// india :map
		// k-v	
	Map <String , List<String>>india=new HashMap<String,List<String>>();
	india.put("Maharashtra", maharashtra);
	india.put("Gujrat", gujrat);

	
	//public Map<String,List<String>>getCountry2(){

	List<String> Arizona =new ArrayList<String>();
	Arizona.add("phoenix");
	Arizona.add(" mesa");
	Arizona.add("Tucson");
	
	List<String> Alaska=new ArrayList<String>();
	Alaska.add("gakona");
	Alaska.add("kenai");
	Alaska.add("Wasilla");	
	
	Map<String,List<String>> USA =new HashMap<String,List<String>>();
	USA.put("ARIZONA", Arizona);
	USA.put("Alaska", Alaska);
	Map <String , Map<String,List<String>>>world =new HashMap<String,Map<String,List<String>>>();
	world.put("INDIA", india);
	world.put("usa", USA);
	return world;
	
	}	
	public static void main(String[] args) {
		world w=new world();
		Map<String,Map<String,List<String>>> worldmap=w.getCountry();
		System.out.println(worldmap);
		// key setst
		Set<String> set=worldmap.keySet();
		System.out.println(set);
		Iterator<String> itr=set.iterator();
		while(itr.hasNext()) {
			String countryname=itr.next();		
			System.out.println(countryname);			
			Map<String, List<String>> statelist=worldmap.get(countryname);
			Set<String> states=statelist.keySet();
			System.out.println(states);
			Iterator<String> itr1=states.iterator();
			while(itr1.hasNext()) {
				String statenames=itr1.next();
				System.out.println(statenames);
				Map<String,List<String>> cities=worldmap.get(statenames);
				Set<String> city=cities.keySet();
				Iterator   <String> itrcity  = city.iterator();
				while(itrcity.hasNext()) {
					String cityofstate=itrcity.next();
					System.out.println(cityofstate);
				}
			
				
				
				
				
				
			}
			
			
			
		}				
 
		}
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	

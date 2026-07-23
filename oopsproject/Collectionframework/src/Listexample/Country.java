package Listexample;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Country {
	public List<List<List<String>>> addcountry() {
		
		List<String> maharashtra = new ArrayList<String>();
		maharashtra.add("jalna");
		maharashtra.add("sambhajinagar");
		maharashtra.add("pune");
		
		List<String> gujrat = new ArrayList<String>();
		gujrat.add("surat");
		gujrat.add("gandhinagar");
		gujrat.add("vapi");
		
		List<List<String>> india=new ArrayList<List<String>>();
		india.add(maharashtra);
		india.add(gujrat);
		
		List<String> Arizona=new ArrayList<String>();
		Arizona.add("phoenix");
		Arizona.add("mesa");
		Arizona.add("Tucson");
		
		List<String> Alaska=new ArrayList<String>();
		Alaska.add("gakona");
		Alaska.add("kenai");
		Alaska.add("Wasilla");
		
		List<List<String>> USA= new ArrayList<List<String>>();
		USA.add(Alaska);
		USA.add(Arizona);

		
		List<List<List<String>>> world =new ArrayList<List<List<String>>>();
		world.add(india);
		world.add(USA);
		return world;
	     
	}

	public static void main(String[] args) {
		Country c = new Country();
		List<List<List<String>>> world = c.addcountry();
		System.out.println(world);
		System.out.println("******using iterator way******");
		Iterator<List<List<String>>> itr = world.iterator();
		while (itr.hasNext()) {
			List<List<String>> countrylist= itr.next();
			//System.out.println(countrylist);
			Iterator<List<String>> itr1 = countrylist.iterator();
			while (itr1.hasNext()) {			
				List<String >statename = itr1.next();
			//	System.out.println(statename);	
				Iterator<String> itr2=statename.iterator();
				while(itr2.hasNext())	{
					String cityname=itr2.next();
					System.out.println(cityname);
				}
			} 
		}
	
		System.out.println("********for each loop*******");
		for (List<List<String>> countrylist :world ) {
			
			for (List<String> statelist : countrylist) {
				for(String citylist:statelist) {
					System.out.println(citylist);
				}
			
					
					
				}
			}

      }

}

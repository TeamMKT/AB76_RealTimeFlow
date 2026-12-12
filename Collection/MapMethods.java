package Collection;

import java.util.HashMap;
import java.util.Map;

public class MapMethods {

	public static void main(String[] args) {

		Map<Integer, String> m1=new HashMap<Integer,String>();
		m1.put(1, "Vismaya");
		m1.put(2, "Vinaya");
		m1.put(3, "Vidisha");
		m1.put(4, "Vina");
		m1.put(7, "Viraj");
		m1.put(6, "Viru");
		System.out.println(m1);
		
		Map<Integer, String> m2=new HashMap<Integer,String>();
		m2.put(1, "Vismaya");
		m2.put(2, "Vinaya");
		m2.put(3, "Vidisha");
		m2.put(4, "Vina");
		m2.put(7, "Viraj");
		m2.put(6, "Viru");
		System.out.println(m2);
		
		System.out.println(m1.isEmpty());
		System.out.println(m1.equals(m2));
		m1.putIfAbsent(8, "Sushant");
		
		System.out.println(m1.remove(4,"Vina"));
		System.out.println("After removing map m1-->"+m1);
		
		
		
	}

}

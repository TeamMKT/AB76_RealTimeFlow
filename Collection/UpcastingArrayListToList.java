package Collection;

import java.util.ArrayList;
import java.util.List;

public class UpcastingArrayListToList {

	public static void main(String[] args) {
		
		List<Object> lst= new ArrayList<Object>();
		
		lst.add("Smita");
		lst.add("S");
		lst.add(34);
		lst.add(111);
		lst.add(19.6);
		lst.add(null);
		System.out.println(lst);
		System.out.println("Size-->"+lst.size());
		
		lst.remove(0);
		System.out.println(lst);
		
		lst.add(111);
		System.out.println(lst);
		
		lst.addFirst("Viru");
		lst.addLast("Smita");
		System.out.println(lst);
		System.out.println("Size-->"+lst.size());
		
		
		
		
	}

}

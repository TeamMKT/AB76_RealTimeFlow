package Collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class IteratorAndListIterator {

	public static void main(String[] args) {
		
		ArrayList<Object> arlst=new ArrayList<Object>();
		
		arlst.add(11);
		arlst.add(14);
		arlst.add(14);
		arlst.add("Smita");
		arlst.add(18);
		arlst.add(78);
		
		System.out.println("Iterator");
		Iterator<Object> it = arlst.iterator();
		
		while(it.hasNext())
		{
			System.out.println(it.next());
		}
		
		System.out.println("ListIterator");
		
		ListIterator<Object> lstit=arlst.listIterator();
		
		while(lstit.hasNext())
		{
			System.out.println(lstit.next());
		}
		}
	}



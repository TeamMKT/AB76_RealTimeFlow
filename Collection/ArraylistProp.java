package Collection;

import java.util.ArrayList;
import java.util.Iterator;

public class ArraylistProp {

	public static void main(String[] args) {
		
		ArrayList<Object> arlst=new ArrayList<Object>();
		
		arlst.add(11);
		arlst.add(14);
		arlst.add(14);
		arlst.add("Smita");
		arlst.add(18);
		arlst.add(78);
		System.out.println(arlst);
		System.out.println("Size-->"+arlst.size());
		arlst.add(null);
		for(int i=0;i<arlst.size();i++)
		{
			System.out.println("From for loop-->"+arlst.get(i));
		}
		
		Iterator <Object>it=arlst.iterator();
		
		while(it.hasNext())
		{
			System.out.println(it.next());
		}
		
		arlst.add('X');
		arlst.add(111);
		arlst.remove(0);
		arlst.add(null);
		System.out.println(arlst);
		System.out.println("Size-->"+arlst.size());
		
		
		}

}

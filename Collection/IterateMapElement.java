package Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
public class IterateMapElement {
public static void main(String[] args) {
		
		Map<String,Integer> m1=new HashMap<String,Integer>();
		m1.put("Marathi",80);
		m1.put("English",70);
		m1.put("Hindi",86);
		m1.put("Maths",85);
		System.out.println(m1);
		System.out.println(m1.keySet());
		System.out.println("***Iterating using KeySet***");
		for(String s :m1.keySet())
		{
			System.out.println(s);
		}
		System.out.println("***Iterating using Values***");
		for(Integer i :m1.values())
		{
			System.out.println(i);
		}
		System.out.println("***Iterating using entrySet***");
		for(Entry<String, Integer> s :m1.entrySet())
		{
			System.out.println(s);
		}
		
		System.out.println("****Iterating using Iterator****");
		Set<Entry<String, Integer>> coll=m1.entrySet();
		Iterator<Entry<String, Integer>> it=coll.iterator();
		
		while(it.hasNext())
		{
			 System.out.println(it.next());
		}
		

}
}
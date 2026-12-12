package Collection;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Vector;
public class VectorClass {

	public static void main(String[] args) {
		
		Vector<String> v1=new Vector<String>();
		v1.addElement("Smita");
		v1.addElement("Viru");
		v1.addElement("Vinaya");
		v1.addElement("Vismaya");
		v1.addElement("Sushant");
		v1.addElement("Omkar");
		System.out.println(v1);
		
		Enumeration<String> e1=v1.elements();
		
		System.out.println("***Enumeration***");
		
		while(e1.hasMoreElements())
		{
			System.out.println(e1.nextElement());
		}

		Iterator<String>i1=v1.iterator();
		
		System.out.println("***Iterator***");
		
		while(i1.hasNext())
		{
			System.out.println(i1.next());
		}
		
		ListIterator<String> i2=v1.listIterator();
				
		System.out.println("***ListIterator***");
		while(i2.hasNext())
		{
			System.out.println(i2.next());
		}
		
	}

}

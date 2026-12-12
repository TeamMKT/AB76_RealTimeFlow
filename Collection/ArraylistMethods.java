package Collection;

import java.util.ArrayList;

public class ArraylistMethods {

	public static void main(String[] args) {
		
		ArrayList<Object> arrlst=new ArrayList<Object>();
		arrlst.add("Smita");
		arrlst.add('S');
		arrlst.add(111);
		arrlst.add(true);
		arrlst.add(75.5);
		arrlst.add(1234);
		System.out.println(arrlst);
		
		ArrayList<String> lststr1=new ArrayList<String>();
		lststr1.add("Vishu");
		lststr1.add("Vinu");
		lststr1.add("Vir");
		ArrayList<String> lststr2=new ArrayList<String>();
		lststr2.add("Vishu");
		lststr2.add("Vinu");
		lststr2.add("Viru");
		System.out.println(lststr1.equals(lststr2));
		
		System.out.println(arrlst.addAll(lststr2));
		System.out.println(arrlst);
		
		System.out.println(arrlst.containsAll(lststr1));
		
		
		
		
		
		
		
		
		
	}

}

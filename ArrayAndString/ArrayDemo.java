package ArrayAndString;

import java.util.ArrayList;
import java.util.Arrays;

public class ArrayDemo {
	@Override
	public String toString()
	{
		return "Smita";
	}

	public static void main(String[] args) {
		ArrayList<Object> arrlst=new ArrayList<Object>();
		arrlst.add("Smita");
		arrlst.add('S');
		arrlst.add(111);
		arrlst.add(true);
		arrlst.add(75.5);
		arrlst.add(1234);
		System.out.println(arrlst);
		
		String arr[]= {"Smita","Viru"};
		System.out.println(Arrays.toString(arr));
		
		ArrayDemo a1= new ArrayDemo();
		System.out.println(a1);
		
	}

}

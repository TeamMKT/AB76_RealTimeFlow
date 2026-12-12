package ArrayAndString;

import java.util.Arrays;

public class ArraysEquals {

	public static void main(String[] args) {
		
		 String [] name=new String [5];
			
	        name[0]="Viru";
	        name[1]="Smita";
	        name[2]="Vismaya";
	        name[3]="Vinaya";
	        name[4]="Manasvi";
	        
 String [] cpname=new String [5];
			
	        cpname[0]="Viru";
	        cpname[1]="Smita";
	        cpname[2]="Vismaya";
	        cpname[3]="Vinaya";
	        cpname[4]="Manasvi";
	        
	       boolean b= Arrays.equals(name, cpname);
	        
	        if (b)
	        {
	        	System.out.println("Arrays are equal");
	        }
	        else
	        {
	        	System.out.println("Arrays are not equal");
	        }
	          

	}

}

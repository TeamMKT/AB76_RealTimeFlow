package ArrayAndString;

import java.util.Arrays;

public class CopyArray {

	public static void main(String[] args) {
		
        String [] name=new String [5];
		
        name[0]="Viru";
        name[1]="Smita";
        name[2]="Vismaya";
        name[3]="Vinaya";
        name[4]="Manasvi";
        
        String [] cpname=new String [name.length];
        
        for(int i=0;i<name.length;i++)
        {
        	cpname[i]=name[i];
        }
        
        System.out.println("First Array is -->"+Arrays.toString(name));
        System.out.println("Copied Array is -->"+Arrays.toString(cpname));

	}

}

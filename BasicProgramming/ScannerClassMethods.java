package BasicProgramming;

import java.util.Scanner;

public class ScannerClassMethods {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter any string");
		String name=sc.nextLine();
		System.out.println(name);
		
		System.out.println("Enter no1");
		int no1=sc.nextInt();
		System.out.println("Enter no2");
		int no2=sc.nextInt();
		
		int addition=no1+no2;
		System.out.println("Addition of no1 and no2 is:");
		System.out.println(addition);
		sc.close();

	}

}

package BasicProgramming;

import java.util.Scanner;

public class AreaAndCircumferenceOfCircle {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter radius of Circle");
		double radius=sc.nextDouble();
		double area=Math.PI * radius*radius;
		System.out.println("Area of the Circle is:");
		System.out.println(area);
		
		double circum=2 * Math.PI *radius;
		System.out.println("Circumference of the Circle is:");
		System.out.println(circum);
		sc.close();
		
		
		

	}

}

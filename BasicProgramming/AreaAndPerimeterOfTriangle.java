package BasicProgramming;

import java.util.Scanner;

public class AreaAndPerimeterOfTriangle {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter base of the triangle");
		double base=sc.nextDouble();
		System.out.println("Enter height of the triangle");
		double height=sc.nextDouble();
		
		double area=(base*height)/2;
		
		System.out.println("Area of the Triangle is: ");
		System.out.println(area);
		
		System.out.println("Enter side1 of the Triangle : ");
		double side1=sc.nextDouble();
		System.out.println("Enter side2 of the Triangle : ");
		double side2=sc.nextDouble();
		System.out.println("Enter side3 of the Triangle : ");
		double side3=sc.nextDouble();
		
		double perimeter=side1+side2+side3;
		System.out.println("Perimeter of the triangle is");
		System.out.println(perimeter);
		
		
		sc.close();

	}

}

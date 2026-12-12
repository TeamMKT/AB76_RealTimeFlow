package BasicProgramming;

import java.util.Scanner;

public class AreaAndPerimeterOfRectangle {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter length of the rectangle");
		double length=sc.nextDouble();
		System.out.println("Enter width of the rectangle");
		double width=sc.nextDouble();
		
		double area=length*width;
		
		System.out.println("Area of the Rectangle is: ");
		System.out.println(area);
		
		double perimeter=2 *(length + width);
		System.out.println("Perimeter of the Rectangle is:");
		System.out.println(perimeter);
		sc.close();

	}

}

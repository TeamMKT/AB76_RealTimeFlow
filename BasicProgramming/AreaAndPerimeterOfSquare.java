package BasicProgramming;

import java.util.Scanner;

public class AreaAndPerimeterOfSquare {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter side length of the Square");
		double sidelength=sc.nextDouble();
		
		double area= sidelength * sidelength;
		System.out.println("Area of the Square is:");
		System.out.println(area);
		
		double perimeter= 4 * sidelength;
		System.out.println("Perimeter of square is:");
		System.out.println(perimeter);
		
		sc.close();
		

	}

}

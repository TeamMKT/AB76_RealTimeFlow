package Basic_Programming2;

import BasicProgramming.InterfaceAccessSpecifier;

public class InterfaceAccessSpecifierDemo implements InterfaceAccessSpecifier {

	public static void main(String[] args) {
		
		InterfaceAccessSpecifierDemo ia=new InterfaceAccessSpecifierDemo();
		ia.display();
		ia.print();

	}

	public void display() 
	{
		
		System.out.println("From Display method");
	}

	
	public void print()
	{
		System.out.println("From Print method");
	}

}

package Basic_Programming2;

public class SupercallingParent {
	
	
	SupercallingParent()
	{
		this("smita");
		System.out.println("I am from Supercalling Parent class non parameterized");
	}
	
	
	SupercallingParent(String name)
	{
		
		System.out.println("I am from Supercalling Parent parameterised");
	}

}

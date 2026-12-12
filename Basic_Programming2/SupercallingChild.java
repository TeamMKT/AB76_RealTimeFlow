package Basic_Programming2;

public class SupercallingChild extends SupercallingParent{
	
	
	SupercallingChild()
	{
		
		super("Smita");
		System.out.println("Non-Parameterised constructor from Supercalling Child Class");
	}
	
	SupercallingChild(int a)
	{
		
		System.out.println("Parameterised Constructor from Supercalling Child Class");
	}

	public static void main(String[] args) {
		
		new SupercallingChild();
		
		System.out.println("2nd calling");
		new SupercallingChild(23);
	}

}

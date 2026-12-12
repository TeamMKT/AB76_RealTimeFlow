package Basic_Programming2;

public class OverridingParent extends OverridingGrand{
	
	
	public void house()
	{
		super.house();
		System.out.println("This is parent's House");
	}
	
	public void car()
	{
		super.car();
		System.out.println("This is Parent car");
	}

}

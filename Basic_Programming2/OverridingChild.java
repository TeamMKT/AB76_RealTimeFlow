package Basic_Programming2;

public class OverridingChild extends OverridingParent{
	
	public  void house()
	{
		System.out.println("This is child's House");
		super.house();
		
	}
	
	public void car()
	{
		System.out.println("This is Child car");
		super.car();
	}

	public static void main(String[] args) {
		
		OverridingChild obj= new OverridingChild();
		obj.house();
		obj.car();
		
		/*OverridingParent obj1 = new OverridingParent();
		obj1.car();
		obj1.house();*/
		

	}

}

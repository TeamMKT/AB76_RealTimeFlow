package Basic_Programming2;

public class SingleInheritanceChild extends SingleInheritanceParent{
	
	static void subtraction(int n1,int n2) 
	{
		
		int sub=n1-n2;
		System.out.println(sub);
	}

	public static void main(String[] args) {
		
		System.out.println("Parent class method");
		addition(10,20);
		System.out.println("child class method");
		subtraction(20,10);

	}

}

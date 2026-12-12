package BasicProgramming;

public class ThisCallingStatement {
	
	ThisCallingStatement ()
	{
		this(10);
		System.out.println("This is constructor 1");
	}
	ThisCallingStatement (int a)
	{
		this("Smita");
		System.out.println("This is constructor 2");
	}
	ThisCallingStatement (String name)
	{
		System.out.println("This is constructor 3");
		
	}

	public static void main(String[] args) {
		
		new ThisCallingStatement ();

	}

}

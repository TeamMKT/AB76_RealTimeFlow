package BasicProgramming;

public class ConstructorOverloading {
	
	ConstructorOverloading()
	{
		System.out.println("This is Non-parameterised Constructor");
	}
	ConstructorOverloading(String name)
	{
		System.out.println("This is one parameterised constructor");
	}
	ConstructorOverloading(int a ,int b)
	{
		System.out.println("This is two parameterised constructor");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		new ConstructorOverloading();
		new ConstructorOverloading("smita");
		new ConstructorOverloading(2,4);
		
		

	}

}

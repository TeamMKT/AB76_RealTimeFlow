package BasicProgramming;

public class LocalAndGlobalVariable {
	
	static int c=20;//global variable
	static int d=60;//global variable

	static void addition(int a, int b)//local variables
	{
		int sum = a+b;
		System.out.println("local variable addition is"); 
	    System.out.println(sum);
		
		int sum1=c+d;
		System.out.println("global variable addition is");
		System.out.println(sum1);
	}
	
	public static void main(String[] args) {
		
		addition(3,6);

	}

}

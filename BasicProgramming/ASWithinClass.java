package BasicProgramming;

public class ASWithinClass {
	
	
	public static int var1=10;
	protected static int var2=20;
	static int var3=50;
	private static int var4=40;
	
	public static void display()
	{
		System.out.println("Welcome");
	}
	
	protected static void displayname()
	{
		System.out.println("Smita");
	}
	
	static void displaymidname()
	{
		System.out.println("Virpaksha");
	}
	private static void displaysurname()
	{
		System.out.println("Phutane");
	}
	
	
	public static void main(String[] args) {

     System.out.println(var1);
     System.out.println(var2);
     System.out.println(var3);
     System.out.println(var4);
     
     
     display();
     displayname();
     displaymidname();
     displaysurname();

	}

}

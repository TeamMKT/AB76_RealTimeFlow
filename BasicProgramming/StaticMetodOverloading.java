package BasicProgramming;

public class StaticMetodOverloading {
	
	static void displayname()
	{
		System.out.println("Static method with no arguments");
	}
	
	static void displayname(String firstname) 
	{
		System.out.println(firstname);
	}
	
	static void displayname(String name,String surname)
	{
		System.out.println(name);
		System.out.println(surname);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		displayname();
		displayname("Smita");
		displayname("Smita","Phutane");
	}

}

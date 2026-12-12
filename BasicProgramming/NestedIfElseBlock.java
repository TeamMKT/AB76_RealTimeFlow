package BasicProgramming;

public class NestedIfElseBlock {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int age=34;
		boolean license= true;
		
		if(age>=18)
		{
			if(license)
			{
			   System.out.println("You can drive");
			}
			else 
			{
				System.out.println("Get license and then drive");
			}
			
			
		}
		else
		{
			System.out.println("You are too young to drive");
		}
		

	}

}

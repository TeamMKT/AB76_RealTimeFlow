package BasicProgramming;

public class UpdateInstaceVariable {
	
	int g2=35;

	public static void main(String[] args) {
		
		 System.out.println("before updating instance variable g2:");
		 UpdateInstaceVariable o1=new UpdateInstaceVariable();
         System.out.println(o1.g2);
         
         o1.g2=200;
         System.out.println("After updating instance variable g2:");
         System.out.println(o1.g2);
	}

}

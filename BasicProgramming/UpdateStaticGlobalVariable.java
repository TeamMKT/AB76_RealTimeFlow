package BasicProgramming;

public class UpdateStaticGlobalVariable {
	
	static int g1=69;

	public static void main(String[] args) {
		
		
		 System.out.println("before updating global variable g1:");
         System.out.println(g1);
         g1=94;
         System.out.println("After updating global variable l1:");
         System.out.println(g1);
	}

}

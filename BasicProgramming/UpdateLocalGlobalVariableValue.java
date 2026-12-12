package BasicProgramming;

public class UpdateLocalGlobalVariableValue {
	
	static int g1=45;
	int g2=35;
	
	public static void main(String[] args) 
	{
		
         int l1=20;
        
         System.out.println("before updating local variable l1:");
         System.out.println(l1); 
         l1=56;
         System.out.println("After updating local variable l1:");
         System.out.println(l1);
         
         //Global variable
         System.out.println("before updating global variable g1:");
         System.out.println(g1);
         g1=34;
         System.out.println("After updating global variable l1:");
         System.out.println(g1);
         
         System.out.println("before updating instance variable g2:");
         UpdateLocalGlobalVariableValue o1=new UpdateLocalGlobalVariableValue();
         System.out.println(o1.g2);
         
         o1.g2=200;
         System.out.println("After updating instance variable g2:");
         System.out.println(o1.g2);
         
         
         
	}

}

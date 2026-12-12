package BasicProgramming;

import Basic_Programming2.MultilevelParent;

public class MuntilevelChild extends MultilevelParent {
	
	public static void division(int a,int b)
	{
		int div=a/b;
		System.out.println(div);
	}
	
	

	public static void main(String[] args) {
		
		
		addition(8,80);
		subtraction(20,10);
		multiplication(5,4);
		division(6,2);
		
		}

}

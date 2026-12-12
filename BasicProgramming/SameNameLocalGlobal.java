package BasicProgramming;

public class SameNameLocalGlobal {
 static int a=8;
 static int b=4;
 
 public static void add()
 {
	 int a=34;
	 int b=23;
	 System.out.println("before updating a: "+a);
     a=20;
     System.out.println("After updating a: "+a);
	 int sum =a+b;
	 System.out.println(sum);
	 
 }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		add();
		int sum=a+b;
		System.out.println("global variable sum");
		System.out.println(sum);
		
	}

}

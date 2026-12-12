package BasicProgramming;

import Basic_Programming2.AccessSpecifierDemo1;


public class AccessSpecifierDemo {
	static int a=23;

	public static void main(String[] args) {
		
        AccessSpecifierDemo1 a1=new AccessSpecifierDemo1();
        a1.display();
        System.out.println("before updating a: "+a);
        a=20;
        System.out.println("After updating a: "+a);

	}

}

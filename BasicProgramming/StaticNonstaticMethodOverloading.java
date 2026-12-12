package BasicProgramming;

public class StaticNonstaticMethodOverloading {
	
	static void add(int num1,int num2)
	{
		int sum1=num1+num2;
		System.out.println(sum1);
	}

	static void add(int a,int b,int c)
	{
		int add=a+b+c;
		System.out.println(add);
	}
	
	void multi(int no1,int no2)
	{
		int product=no1*no2;
		System.out.println(product);
	}
	
	void multi(int n1,int n2,int n3)
	{
		int pro=n1*n2*n3;
		System.out.println(pro);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		StaticNonstaticMethodOverloading obj=new StaticNonstaticMethodOverloading();
		add(4,5);
		add(4,3,6);
		obj.multi(3, 5);
		obj.multi(2,4,7);
		
		
	}

}

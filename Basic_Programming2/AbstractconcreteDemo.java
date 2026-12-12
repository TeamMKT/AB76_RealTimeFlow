package Basic_Programming2;
abstract class AbCon{
	
	static int n1=20;
	static int n2=2;
	
	abstract void Addition();
	abstract void Subtract();
	public static void Multiplication() 
	{
		int mul=n1*n2;
		System.out.println("From concrete method Multiplication");
		System.out.println("Multiplication is="+mul);
	}
	
	public static void Division() 
	{
		int div=n1/n2;
		System.out.println("From concrete method Division");
		System.out.println("Division is="+div);
	}
	
}
public class AbstractconcreteDemo extends AbCon{

	void Addition() 
	{
		int add=n1+n2;
		System.out.println("From abstract method add");
		System.out.println("Addition is="+add);
	}
	void Subtract()
	{
		int sub=n2-n1;
		System.out.println("From abstract method Subtract");
		System.out.println("Subtraction is="+sub);
	}
	public static void main(String[] args) {
		AbstractconcreteDemo abc=new AbstractconcreteDemo();
		abc.Addition();
		abc.Subtract();
		Multiplication();
		Division();
		
	}

}

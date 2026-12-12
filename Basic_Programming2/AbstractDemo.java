package Basic_Programming2;


abstract class ADemo{
	
	abstract void add();
}

public class AbstractDemo extends ADemo {
	
	

	public static void main(String[] args) {
		
		AbstractDemo ab=new AbstractDemo();
		
		ab.add();
		

	}

	void add() {
		
		int a=12,b=30,add;
		
		add=a+b;
		System.out.println(add);
		
		
		
		
	}

}

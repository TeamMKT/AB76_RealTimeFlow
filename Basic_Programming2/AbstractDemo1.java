package Basic_Programming2;
abstract class AbParent{
	abstract void displayname();
	abstract void displaymidname();
	public static void displaysurname() {
		
		System.out.println("From display surname concrete method");
	}
	
}
public class AbstractDemo1 extends AbParent{
	
	public static void main(String[] args) {
		AbstractDemo1 obj=new AbstractDemo1();
		obj.displayname();
		obj.displaymidname();
		displaysurname();
		
	}
	
	public void displayname() {
		
		System.out.println("From display name abstract method");
		
	}

	
	public void displaymidname() {
		
		System.out.println("From display midname abstract method");
	}

}

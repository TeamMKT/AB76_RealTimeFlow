package BasicProgramming;

public class NonStaticMethodOverloading {
	
	void studentId(String name,int roll_num) 
	{
		System.out.println(name);
		System.out.println(roll_num);
	}
	
	void studentId(String name,String surname,int roll_num)
	{
		System.out.println(name);
		System.out.println(surname);
		System.out.println(roll_num);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		NonStaticMethodOverloading nso= new NonStaticMethodOverloading();
		nso.studentId("Vinaya",28);
		nso.studentId("Vinaya","Phutane",22);

		
	}

}

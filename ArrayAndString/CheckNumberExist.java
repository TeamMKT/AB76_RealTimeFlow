package ArrayAndString;

public class CheckNumberExist {

	public static void main(String[] args) {

		int [] roll_no=new int[5];
		
		roll_no[0]=11;
		roll_no[1]=12;
		roll_no[2]=13;
		roll_no[3]=14;
		roll_no[4]=16;
		
		
		

		
		
		for(int i=0;i<roll_no.length;i++)
		{
			if(roll_no[i]==14)
			{
				System.out.println("Yes roll_no is exist at index-->"+i);
			}
			
		}

	}

}

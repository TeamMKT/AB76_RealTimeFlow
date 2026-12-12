package ArrayAndString;

public class AverageOfArray {

	public static void main(String[] args) {
		
		int [] marks=new int[4];
		
		marks[0]=65;
		marks[1]=75;
		marks[2]=85;
		marks[3]=95;
		int mrksum=0;
		
		for(int i=0;i<marks.length;i++)
		{
			
			mrksum=mrksum+marks[i];
		}
		
		System.out.println("Total sum of Marks-->"+mrksum);
		
		int average=mrksum/marks.length;
		
		System.out.println("Average of Array-->"+average);
		
		

	}

}

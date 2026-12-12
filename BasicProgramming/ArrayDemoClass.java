package BasicProgramming;

import java.util.Arrays;

public class ArrayDemoClass {

	public static void main(String[] args) {
		
		int Student_Roll_no[]=new int[5];
		
		Student_Roll_no[0]=1;
		Student_Roll_no[1]=6;
		Student_Roll_no[2]=9;
		Student_Roll_no[3]=12;
		Student_Roll_no[4]=18;
		System.out.println(Arrays.toString(Student_Roll_no));

		String StudentName[]=new String[5];
		
		StudentName[0]="Viru";
		StudentName[1]="Smita";
		StudentName[2]="Vismaya";
		StudentName[3]="Vinaya";
		StudentName[4]="Vidisha";
		
		System.out.println(Arrays.toString(StudentName));
		
		char ch[]=new char[5];
		
		ch[0]='A';
		ch[1]='T';
		ch[2]='K';
		ch[3]='G';
		ch[4]='B';

		System.out.println(Arrays.toString(ch));
		
		

	}

}

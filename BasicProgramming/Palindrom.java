package BasicProgramming;

import java.util.Scanner;

public class Palindrom {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter any string");
		String input=sc.nextLine();
		String output="";
		
		for(int i=input.length()-1;i>=0;i--)
		{
			char ch=input.charAt(i);
			output=output+ch;
		}
		
		System.out.println("input String="+input);
		System.out.println("Output string="+output);

		if(input.equals(output))
		{
			System.out.println("Given String is Palindrome");
		}
		else
		{
			System.out.println("Given String is not Palindrome");
		}
		
		sc.close();

	}

}

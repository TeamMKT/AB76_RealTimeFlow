package ArrayAndString;

import java.util.Arrays;

public class AnagramDemo {

	public static void main(String[] args) {
		
		String str1="saw";
		String str2="was";
		
		if(str1.length()!=str2.length())
		{
			
			System.out.println("String is not an Anagram");
		}
		else
		{
			
			
			char[] c1=str1.toCharArray();
			char[] c2=str2.toCharArray();
			
			Arrays.sort(c1);
			Arrays.sort(c2);
			
			
			if(Arrays.equals(c1, c2))
			{
				System.out.println("String is an Anagram");
			}
			else
			{
				System.out.println("String is not an Anagram");
			}
			
		}

	}

}

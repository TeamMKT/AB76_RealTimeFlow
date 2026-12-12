package ArrayAndString;

public class StringFindAlphaNumSpcSchar {
	static int AlphaCount=0;
	static int NumCount=0;
	static int SpaceCount=0;
	static int SplCharCount=0;
	public static void main(String[] args) {
		
		String str="Smita@#? 1990";
		
		char[] charArray=str.toCharArray();
		
		for(int i=0;i<charArray.length;i++)
		{
			boolean charAlpha=Character.isAlphabetic(charArray[i]);
			
			if(charAlpha==true)
			{
				AlphaCount++;
			}
			
			boolean charNum=Character.isDigit(charArray[i]);
			
			if(charNum==true)
			{
				NumCount++;
			}
			
			boolean charSpace=Character.isWhitespace(charArray[i]);
			
			if(charSpace==true)
			{
				SpaceCount++;
			}
			
			SplCharCount=str.length()-(AlphaCount+NumCount+SpaceCount);
			}
		System.out.println("Total Alphabets are-->"+AlphaCount);
		System.out.println("Total Numbers are-->"+NumCount);
		System.out.println("Total Blank Spaces are-->"+SpaceCount);
		System.out.println("Total Special Characters are-->"+SplCharCount);
		
		}

}

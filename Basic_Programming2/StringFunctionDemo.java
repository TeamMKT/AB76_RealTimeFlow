package Basic_Programming2;

public class StringFunctionDemo {

	public static void main(String[] args) {
		
		String str="Sanmati ";
		String str2="Sanmati";
		char c=str.charAt(0);
		System.out.println(c);
		
		String str1=str.concat("Vidyalay");
		System.out.println(str1);
		System.out.println(str1.contains("Vidyalay"));
		System.out.println(str1.length());
		System.out.println(str1.toUpperCase());
		
		System.out.println(str1.toLowerCase());
		
		System.out.println(str1.substring(8));
		
		System.out.println(str1.substring(0, 13));
		
		System.out.println(str1.equals(str));
		
		System.out.println(str.equalsIgnoreCase(str2));
		
		System.out.println(str1.replace("Sanmati", "Kanya"));
		
		System.out.println(str1.matches("(.*)lay"));
		
		System.out.println(str1.matches("San(.*)"));
		
		System.out.println(str.isEmpty());
		
		System.out.println(str1.indexOf("V"));
		
		
		

	}

}

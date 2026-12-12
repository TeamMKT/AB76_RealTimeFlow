package ArrayAndString;

public class MutableImmutableString {

	public static void main(String[] args) {
		
		String str = "Smita";
        str.concat(" Phutane");
        System.out.println("String after concat-->" + str); 
        
        StringBuffer strBuff=new StringBuffer("Smita");
        strBuff.append(" Phutane");
        System.out.println("String after append-->" + strBuff); 
        
        StringBuilder strBuild=new StringBuilder("Vismaya");
        strBuild.append(" Phutane");
        System.out.println("String after append-->" + strBuild); 

	}

}

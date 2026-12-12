package ArrayAndString;

public class MethodsOfSBfansSBl {

	public static void main(String[] args) {
		
		StringBuffer sbf=new StringBuffer("Smita");
		StringBuilder sbl=new StringBuilder("Virpaksha");
		
		System.out.println(sbf.append(" Phutane"));
		System.out.println(sbl.append("Phutane"));
		
		System.out.println(sbf.insert(6, "Virpaksha"));
		System.out.println(sbl.insert(9, "Appaya"));
		
		System.out.println(sbf.replace(0, 5, "Vismaya"));
		System.out.println(sbl.replace(0, 9, "Kedar"));
		
		System.out.println(sbf.reverse());
		System.out.println(sbl.reverse());
		
		System.out.println(sbf.length());
		System.out.println(sbl.length());
		
		System.out.println(sbf.charAt(0));
		System.out.println(sbl.charAt(0));
		
		System.out.println(sbf.substring(3));
		System.out.println(sbl.substring(3));
		
		System.out.println(sbf.substring(0, 5));
		System.out.println(sbl.substring(0, 8));

		System.out.println(sbf.capacity());
		System.out.println(sbl.capacity());
		
		System.out.println(sbf.delete(0, 3));
		System.out.println(sbl.delete(0, 3));
		
		System.out.println(sbf.deleteCharAt(0));
		System.out.println(sbl.deleteCharAt(0));
		
	}

}

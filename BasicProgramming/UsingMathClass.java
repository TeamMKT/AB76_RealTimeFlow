package BasicProgramming;

public class UsingMathClass {

	public static void main(String[] args) {
		
		int addition=Math.addExact(50, 70);
		System.out.println(addition);
		
		int dcr=Math.decrementExact(addition);
		System.out.println(dcr);
		
		int dvd=Math.divideExact(addition, 2);
		System.out.println(dvd);
		
		int big=Math.max(234, 3245);
		System.out.println(big);
		
		int small=Math.min(34, 20);
		System.out.println(small);
		
		double value=Math.random();
		System.out.println(value);

	}

}

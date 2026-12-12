package Basic_Programming2;


	class InterfaceDemo1 implements InterfaceDemo{

		public static void main(String[] args) {
			InterfaceDemo1 d1=new InterfaceDemo1();
			d1.add();
			d1.subtract();
			
		}
		
		public void add() {
			
			System.out.println("I am from add method");
			
			}

		public void subtract() {
			System.out.println("I am from subtract method");
			
		}
		
		
		
	}




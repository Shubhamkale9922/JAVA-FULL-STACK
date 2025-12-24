package Operators;

public class Bitwiseop {
	public static void main(String[] args) {
		if(false & method1() )
		{
			System.out.println("true");
		}
		else {
			System.out.println("false");
		}
	}
	
	static boolean method1() {
		System.out.println(" in Method1");
		return true;
	}

}

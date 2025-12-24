package Initializer_Pro;

public class Shubham {
	
	Shubham()
	{
		System.out.println("in Constructor");
	}
	{
		System.out.println("in Initializer Block");
	}
	static {
		System.out.println("in Static Initializer Block");
		
	}

}
class Test2{
	public static void main(String[] args) {
		System.out.println("in main");
		Shubham sh =new Shubham();
		Shubham shb =new Shubham();
	}
}

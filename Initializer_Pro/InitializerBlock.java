package Initializer_Pro;

public class InitializerBlock {
	int money;
	{
		money=200;
		System.out.println("In Initializer Block");
	}
	
	InitializerBlock(int money)
	{
		this.money=money;
		System.out.println("in Non PARA Constructor");
		
	}
	

}
class Main{
	public static void main(String[] args) {
		System.out.println("In main");
		InitializerBlock c1 = new InitializerBlock(500);
		System.out.println(c1.money);
		InitializerBlock c2= new InitializerBlock(800);
		System.out.println(c2.money);
	}
}

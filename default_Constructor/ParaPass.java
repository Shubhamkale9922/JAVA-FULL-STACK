package default_Constructor;

public class ParaPass {
	int x;
	String str;

	ParaPass(String args , int cv)
	{
	
	this.str=args;
	this.x=cv;
   
	}
}
class Test1
{
	public static void main(String[] args) {
		System.out.println("Hello Word");
		ParaPass ps = new ParaPass("sd",4);
	}
}

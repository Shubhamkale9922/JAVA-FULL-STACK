package oops;
// coverient    method with diffrent Return Type
public class CoverientMethod {
	
	
	int passvalue(int a) {
		System.out.println("in 1");
		return a;
	}

}
class CoverientMethod2 extends CoverientMethod{
	int passvalue(int a, String dw)
	{
		System.out.println("in 2");
		return a;
	}
}
class Cd{
	public static void main(String[] args) {
		

	CoverientMethod2 mdd = new  CoverientMethod2();
	mdd.passvalue(12,"Rwmakd");
	CoverientMethod m1 = new CoverientMethod();
	m1.passvalue(12);
	}
}


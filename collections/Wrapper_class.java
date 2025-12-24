package collections;

public class Wrapper_class {

	public static void main(String[] args) {
		int i = 18;
		System.out.println(i);
		Integer objI = new Integer(i);  // boxing - int to Interger
		System.out.println(objI);
		
		// char to Character
		char ch = 'a';
		Character objCh = new Character(ch);
		System.out.println(objCh);
		
		// short to Short
		short sh = 1;
		Short objSh = new Short(sh);
		System.out.println(objSh);
		
		// long to Long
		long l = 100000l;
		Long objL = new Long(l);
		System.out.println(objL);
		
		// float to Float
		float f = 1.1f;
		Float objF = new Float(f);
		System.out.println(objF);
		
		// double to Double
		double d = 9.9;
		Double objD = new Double(d);
		System.out.println(objD);
		
		// byte to Byte
		byte by = 0;
		Byte objBy = new Byte(by);
		System.out.println(objBy);
		
		// boolean to Boolean
		boolean boo = true;
		Boolean objBoo = new Boolean(boo);
		System.out.println(objBoo);
		
		
		// char to Character without using new keyword and constructor
		// this is auto boxing
		char cha = 'a';
		Character objCha = cha;
		System.out.println(objCha);
		
		// unboxing
		Integer objInt = new Integer(5);
		int num = objInt;
		System.out.println(num);
				
		// auto unboxing
		int num2 = objInt.intValue();
		System.out.println(num2);
		
		
		
				
	}

}
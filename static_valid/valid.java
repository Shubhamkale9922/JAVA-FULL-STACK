package static_valid;

public class valid {
	
//	 static {
//		System.out.println("In initializer Block");
//	}
//	 final {  // error in final final not use for initializer blocjk
//			System.out.println("In initializer Block");
//		}
	//final  static {
		//	System.out.println("In initializer Block");
		//}
	
	{
		final int rv= 20;  //allow in initializer block
		//static int red=40;// not allow
		// final static  not allow
	}
	static int func;  // allow
	 final int run=0; //allow 
	 static final int fr =30;//allow
       
   static int method1()
	 {
		return 0;
		 
	 }
	final  int method4()
	 {
		return 0;
		 
	 }
	final static int method13()
	 {
		return 0;
		 
	 }
}
// static class ram{   // not allowed
	
//}
// final static class ram{  // not allowed
	
// }
 // final class addr{  //allowed
	
// }

//public valid d= new valid(); 


package oops;


public class Inblock {
	
	int roll;
	String name;
	static  int  PASSING_YEAR=2055;
	
	
	Inblock()
	{
		
	}
	Inblock(int roll,String name)
	{
		this.roll=roll;
		this.name=name;
		 
	}
	
	 static {
		 PASSING_YEAR=2025;
		 System.out.println("in year");
	}
	 {
		System.out.println("in roll");
		roll=30;
	}
	{
		name="Shubham";
		System.out.println("in name");
	}
	
	

}
class Test1{
	final public static void main(String[] args) {
		Inblock ng= new Inblock(12,"er");
		System.out.println(ng.PASSING_YEAR);
		System.out.println(ng.name);
		System.out.println(ng.roll);
	}
}

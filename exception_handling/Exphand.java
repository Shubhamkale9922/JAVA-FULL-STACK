package exception_handling;

public class Exphand {
	 static int age;

	public static void main(String[] args) {
		System.out.println("Hello.. !");
		 age=22;
		checkEligibal(age);
		

	}
	static void checkEligibal(int age)
	{
		try {
			if(age<21)
			{
				
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			
		}
	}

}

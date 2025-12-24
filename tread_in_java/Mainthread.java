package tread_in_java;

public class Mainthread {

	public static void main(String[] args) {
		

		Threadcreat employee=null ;
		for(int i=0;i<5;i++)
		{
			employee = new Threadcreat();
			employee.setName("thread nummber is "+i);
			employee.start();
		}
		
	}

}

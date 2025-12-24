package tread_in_java;

public class Threadcreat extends Thread {
	
	public void run()
	{
		for(int i=0;i<5;i++)
		{
		System.out.println(" "+i +getName());
		}
	}


}

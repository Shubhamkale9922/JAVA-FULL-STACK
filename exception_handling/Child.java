package exception_handling;

import java.lang.*;

public class Child extends Parent{
	public void display() throws ClassNotFoundException{
		System.out.println("Child Method");
		
		throw new ClassNotFoundException();
		
}
}

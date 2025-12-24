package exception_handling;
import java.lang.*;
public class Exmain {

	public static void main(String[] args) {
		Child c = new Child();
		try {
			c.display();
		}
		catch(Exception e)
		{
			System.out.println("Found Exception");
		}

	}

}

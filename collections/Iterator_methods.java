package collections;
import java.util.*;

/* Program To Iterator Methods */

public class Iterator_methods {

	public static void main(String[] args) {
		ArrayList ar= new ArrayList();
		ar.add(12);
		ar.add(232);
		ar.add(45);
		Iterator it = ar.iterator();
		while(it.hasNext())
		{
			System.out.println(it.next());
		}

		
	}

}
 
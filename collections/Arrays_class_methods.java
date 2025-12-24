/* Program To convert Array to list and Perform Operations on List Using Collections and Arrays Class */
/* Date :- 26/4/2025  */
package collections;
import java.util.*;
public class Arrays_class_methods {

	public static void main(String[] args) {
		String[] name1 = {"shubham","Ram","Aanand","Rohit"};
		
		List as = Arrays.asList(name1);
		Iterator it = as.iterator();
		while(it.hasNext())
		{
			System.out.println(it.next());
		}
		System.out.println("After Sorting ---------------------------");
Collections.sort(as);
 it = as.iterator();
while(it.hasNext())
{
	System.out.println(it.next());
}
	}

}

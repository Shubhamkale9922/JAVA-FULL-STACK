

/* Program : for Collections methods     P2   Program for Conversion HashSet To Arraylist*/
/* Date : 25/4/2025 */     
package collections;
import java.util.*;
public class Collection {

	public static void main(String[] args) {
		Set<String> ch = new <String> LinkedHashSet();
		ch.add("S");
		ch.add("H");
		ch.add("U");
		ch.add("B");
		ch.add("H");
		ch.add("A");
		ch.add("M");
		
		List ls=new ArrayList(ch);
		Collections.sort(ls);
		
		
	
		Iterator it = ch.iterator();
		while(it.hasNext())
		{
			System.out.println(it.next());
		}
		
		System.out.println("After sorting");
		
		
	
		it= ls.iterator();
		while(it.hasNext())
		{
			System.out.println(it.next());
		}
		System.out.println("After Reverse");
       
		Collections.reverse(ls);
		it= ls.iterator();
		while(it.hasNext())
		{
			System.out.println(it.next());
		}
		System.out.println("After Sort using Reverse order ");
		// Collections.sort(ls);
		Collections.sort(ls, Collections.reverseOrder());
		it= ls.iterator();
		while(it.hasNext())
		{
			System.out.println(it.next());
		}
	}


}

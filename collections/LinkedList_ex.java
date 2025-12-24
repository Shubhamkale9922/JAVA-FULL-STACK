package collections;
import java.util.*;

public class LinkedList_ex {

	public static void main(String[] args) {
		ArrayList ls= new ArrayList();
		ls.add(23);
		ls.add("shubham");
		ls.add("Bhamshu");
		
		for(Object obj : ls)
		{
			System.out.println(obj);
		}
		
	ArrayList<String> ld= new  <String> ArrayList();
	ld.add("JVM");
	ld.add("Exception Handler");
	ld.add("Run Time Error");
	
		for(Object as:ld)
		{
			System.out.println(as);
		}
		Vector<String> lbd= new  <String> Vector();
		lbd.add("JVM");
		lbd.add("Exception Handler");
		lbd.add("Run Time Error");
		
			for(Object as:lbd)
			{
				System.out.println(as);
			}
			Set<String> lbbd= new  <String> HashSet();
			lbd.add("JVM");
			lbd.add("Exception Handler");
			lbd.add("Run Time Error");
			
				for(Object as:lbd)
				{
					System.out.println(as);
				}
				Map sdf = new   HashMap();
				lbd.add("JVM");
				lbd.add("Exception Handler");
				lbd.add("Run Time Error");
				
					for(Object as:lbd)
					{
						System.out.println(as);
					}
					Queue lbbfd= new  <String> LinkedList();
					lbd.add("JVM");
					lbd.add("Exception Handler");
					lbd.add("Run Time Error");
					
						for(Object as:lbd)
						{
							System.out.println(as);
						}
         		
	}

}

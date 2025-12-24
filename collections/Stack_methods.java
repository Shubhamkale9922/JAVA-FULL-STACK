package collections;
import java.util.*;

public class Stack_methods {

	public static void main(String[] args) {
		Stack stk = new Stack();
		stk.push("Shubham");
		stk.push("Radha");
		stk.push("Krushna");
		stk.push("Ram");
		stk.push("Shyam");
		Iterator fg = stk.iterator();
		

		
		
		
		while(fg.hasNext())
		{
			System.out.println(fg.next());
		}
		System.out.println("After Remove Element ");
	    
		//System.out.println(stk.peek());
		
		stk.pop();
		Iterator fg2 = stk.iterator();
		while(fg2.hasNext())
		{
			System.out.println(fg2.next());
		}

	}

}

package strings_methods;

public class Upper_lower {

	public static void main(String[] args) {
		String str = new String("Shubham");
		System.out.println(str);
		str= str.toUpperCase();
		System.out.println(str);
		System.out.println();
		for(int i=0;i<str.length();i++)
		{
			System.out.println(str.charAt(i));
			
		}
		System.out.println();
		for(int j=str.length()-1;j>=0;j--)
		{
			System.out.println(str.charAt(j));
		}
		

	}

}

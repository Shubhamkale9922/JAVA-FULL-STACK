package oops;

public class overload_return {
	
	int test1(int a ,int b)
	{
		return a+b;
	}
float  test1(float a ,int b)
	{
		return a+b;
	}
	
long test1(long a,long b)
{
	return a+b;
}

public static void main(String[] args) {
	overload_return bcc = new overload_return();
	int a = bcc.test1(12, 12);
float b=	bcc.test1(12,12);
	long c=bcc.test1(12,12);
	
	System.out.println(a);
	System.out.println(b);
	System.out.println(c);
}


}

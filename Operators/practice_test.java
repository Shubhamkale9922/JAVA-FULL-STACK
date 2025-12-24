package Operators;
import java.util.Scanner;

public class practice_test {
// program for logical and bitwise operator
 void p1() {
		int a=1;
		int b=0;
	int c = a-b;
	    boolean b2 =true;
	    boolean b1=false;
		
		if(b2&true)
		{
		System.out.println("condition true");
		}
		else {
			System.out.println("Condition False");
		}
		if(b2&&b1)
		{
			{
				System.out.println("condition true");
				}
			
		}
		else {
			System.out.println("Condition False");
		}
		

	}


//type casting 

void typecast() {
byte b=3;	
 int a =2;
 int br=3;
System.out.println("type casting");
int c=a+b;
System.out.println(c);

float rm=a+br;
System.out.println(rm);	
double dd=c+rm;
System.out.println(dd);
double ln = dd+rm;
System.out.println(ln);
}
int global=50;
static int static1 =20;	
void static_local_global()
{
int local=30;//
System.out.println("in local ="+local);
System.out.println("static"+static1);
System.out.println("Global"+global);
}
//defaault constructor


practice_test(){
	System.out.println("constructor run");
}

void advancedarray()
{
int arr[]= {12,23,23,23,23,2,32,2,3,3};
for(int q:arr)
{
	System.out.println(q);
}

}
void Switchcase()
{
System.out.println("Switch Case");
Scanner sc = new Scanner(System.in);
System.out.println("enter your Text");
String st = sc.nextLine();
sc.close();

switch(st.toLowerCase())
{
case "first":{
	System.out.println("in first");
	break;
}

case "second":{
	System.out.println("in second");
	break;
}
case "third":{
	System.out.println("in Third");
	break;
}
default :{
	System.out.println("in default");
	
}
	
}
}
///all type of if
 void allif()
 {
int a=2,b=4;
if(a==b)
{
	System.out.println("equal");
}
else  {
	

if(a>b)
{
	System.out.println("a is grater ");
}
else if(a>=b)
{
	System.out.println("not equal ");
}
else if(a<b)
{
	System.out.println("b is grater ");
}

 }
 }
 
 // all unary operator
 void unary() {
 int df=3,ff=8;
     df++;
     System.out.println(df);
     ff--;
     System.out.println(ff);
     System.out.println(-ff);
 }
 
 
 public static void main(String[] args) {
	 practice_test t1= new practice_test();
	 //t1.p1();//logical and bitwise
	 //t1.typecast();
	// t1.static_local_global();
	 //t1.advancedarray();
	 t1.Switchcase();
	// t1.allif();
	// t1.unary();
	 ////  WRITE A PROGRAM TO PASS A STRING IN  SWITCH CASES 

	
}
 
 
 
 
 
}

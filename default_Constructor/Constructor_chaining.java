package default_Constructor;

public class Constructor_chaining {

	int d;
		
		Constructor_chaining()
		{     this(34);
			System.out.println("in default canstructor");
		}
		Constructor_chaining(int a)
		{
			
			this.d=a;
			System.out.println("in parameterized canstructor");
		}
		
public static void main(String[] args) {
	Constructor_chaining ch =new Constructor_chaining();
	
}	
		
	};

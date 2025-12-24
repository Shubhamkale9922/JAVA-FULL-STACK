package Explicite_contructors;

public class Expli {
	int id;
	String Name;
	Expli(int id,String Name)
	{
	    id=id;
		Name= Name;
		
		System.out.println(id);
		System.out.println(Name);
		
	
	}
	Expli()
	{
		this.id=10;
		this.Name="Haridas";
		System.out.println(id);
		System.out.println(Name);
	}
	
	

}


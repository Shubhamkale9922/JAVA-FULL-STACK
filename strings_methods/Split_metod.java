package strings_methods;

public class Split_metod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String Hs ="Alia bhatt, Rashmika mandana, Amruta Khanvilker, Apsara wali, ";
		String gf="Salman|Rutwik|Ajay|";
		String [] str=Hs.split(", ");
		String [] ask =gf.split("|");
		
//		for(String names : str)
//		{
//			System.out.println(names);
//		}
		for(String as : ask) {
			System.out.println(as);
		}

	}

}



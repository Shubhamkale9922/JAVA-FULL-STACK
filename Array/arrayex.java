package Array;

public class arrayex {
//
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
  // System.out.println("hello Aniket");
//	}
//	public static void main(String args[]) {
//		System.out.println("Hello Amay");
//	}
	
	public static void main(String []args) {
		int sh[]= {12,23,23,23,34,34};
		
		System.out.println(sh[0]);
		System.out.println(sh[1]);
		System.out.println(sh[2]);
		System.out.println(sh[3]);
		System.out.println(sh[4]);
		System.out.println(sh[5]);
		
		int bh[]=new int[5];
		bh[0]=12;
		bh[1]=34;
		bh[2]=23;
		System.out.println(bh[0]);
		System.out.println(bh[1]);
		System.out.println(bh[2]);
		
		
		String cg[]= new String [4];
		
	      cg[0]="Sanam bewafa";
	      cg[1]="On My Way";
	      cg[2]="run ";
	      cg[3]="Ekach Vada Mauli Dada";
	
		for(int i=0;i<cg.length;i++) {
			System.out.println(cg[i]);
		}
		
		for(int i=cg.length-1;i>0;i--)
		{
			System.out.println(cg[i]);
		}
	}

}

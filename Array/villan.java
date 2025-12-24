package Array;

public class villan {
	int mobile;
	String name;
	int Murdur_no;

	
		villan(int mobile,String name,int Murdur_no){
			this.mobile=mobile;
			this.name=name;
			this.Murdur_no=Murdur_no;
			
		}
		
		public static void main(String[] args) {
			
			villan v1 = new villan(12,"Ravan",223);
			villan v2=new villan(23,"Atmaram",234);
			villan v4= new villan (345,"sakaram",34);
			villan v3= new villan(34,"Bhide",45);
			
			villan   Detail[]= {v1,v2,v3,v4};
			for(int i=0;i<Detail.length;i++)
			{
				System.out.println(Detail[i].mobile);
				System.out.println(Detail[i].name);
				System.out.println(Detail[i].Murdur_no);
			}
		}

	

}

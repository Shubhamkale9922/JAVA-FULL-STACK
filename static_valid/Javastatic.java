package static_valid;

 class Javastatic {   // only final and abstract are use , not Static use
	static class innerclass{
		void show() {
			System.out.println("In Inner Class");
		}
	}

	

}

 
 
  class mdf{
	 public static void main(String[] args) {
		Javastatic.innerclass obj = new Javastatic.innerclass();
		obj.show();
	}
 }
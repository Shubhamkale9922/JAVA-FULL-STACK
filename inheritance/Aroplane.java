package inheritance;

import interfaces.Vehicle1;

public class Aroplane implements Vehicle1 {

	@Override
	public void trunon() {
		System.out.println("Ready to take off");
		
	}

	@Override
	public void trunof() {
		System.out.println("Ready to land");
		
	}

}

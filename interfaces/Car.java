package interfaces;

public  class Car  implements Vehicle1 {	



	@Override
	public void trunon() {
		System.out.println("Ready to Start");
		
	}

	@Override
	public void trunof() {
		System.out.println("Vehicle Stop");
		
	}

}

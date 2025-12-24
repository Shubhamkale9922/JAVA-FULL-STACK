package interfaces;

public  interface men {
 void  getborn();
 default void  die()
 {
	 System.out.println(" I am Diying");
	 salvation();
	 bkchodjindagi();
 }
 default void  reborn()
 {
	 System.out.println(" I am Back");
 }
 private static void salvation()
 {
	 System.out.println("i am at Moksha");
 }
 private static void bkchodjindagi()
 {
	 System.out.println("Lived Bakchod Jindagi");
 }
}

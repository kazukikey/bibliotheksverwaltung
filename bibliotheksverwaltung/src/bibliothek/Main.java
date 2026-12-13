package bibliothek;

public class Main {

	public static void main(String[] args) {
		
		Buch buch1 = new Buch("Papertowns","John Green","3120-20X");
		Buch buch2 = new Buch("The Deal","Elle Kennedy", "2123-10X");
		Buch buch3 = new Buch("it", "Steven Kings", "3213-20X");
		Leser kaya = new Leser(1,"Kaya");
		Leser leo = new Leser(2, "Leo");
		Leser marvin = new Leser(3, "Marvin");
//		System.out.println(buch1);
//		System.out.println(buch2);
//		System.out.println(buch3);
//		System.out.println(kaya);
//		System.out.println(leo);
//		System.out.println(marvin);
//		
//		buch1.setVerfuegbar(false);
//		System.out.print(buch1.isVerfuegbar());
		
		Bibliothek bibliothek = new Bibliothek();
		bibliothek.buchHinzufuegen(buch1);
		bibliothek.buchHinzufuegen(buch2);
		bibliothek.buchHinzufuegen(buch3);
		
		bibliothek.leserHinzufuegen(leo);
		bibliothek.leserHinzufuegen(marvin);
		bibliothek.leserHinzufuegen(kaya);
		
//		bibliothek.alleBuecherAusgeben();	
//
//		System.out.println(bibliothek.buchSuchenNachIsbn("3120-20X"));
//		System.out.println(bibliothek.buchSuchenNachIsbn("2123-10X"));
//		System.out.println(bibliothek.buchSuchenNachIsbn("9999"));
//		for(Buch buch : bibliothek.buecherSuchenNachTitel("paper")) {
//			System.out.println(buch);
//		}
//		for(Buch buch : bibliothek.buecherSuchenNachTitel("PAPER")) {
//			System.out.println(buch);
//		}
//		for(Buch buch : bibliothek.buecherSuchenNachTitel("deal")) {
//			System.out.println(buch);
//		}
//		for(Buch buch : bibliothek.buecherSuchenNachTitel("t")) {
//			System.out.println(buch);
//		}
//		for(Buch buch : bibliothek.buecherSuchenNachTitel("Minecraft")) {
//			System.out.println(buch);
//		}
//		
//		
//		System.out.println(bibliothek.buchHinzufuegen(buch1));
//		
//		bibliothek.alleBuecherAusgeben();
//		
//	}
//	
	

}

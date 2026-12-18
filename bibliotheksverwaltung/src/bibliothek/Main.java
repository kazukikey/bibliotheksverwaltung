package bibliothek;

public class Main {

	public static void main(String[] args) {
		
//		testeGrundklassen();
//		testeBibliothek();
//		testeAusleihe();
//		testeAusleihfunktion();
		testeRueckgabefunktion();
}
	private static void testeGrundklassen() {
		System.out.println("=== Grundklassen ===");
		Buch buch1 = new Buch("Papertowns","John Green","3120-20X");
		Buch buch2 = new Buch("The Deal","Elle Kennedy", "2123-10X");
		Buch buch3 = new Buch("it", "Steven Kings", "3213-20X");
		Leser kaya = new Leser(1,"Kaya");
		Leser leo = new Leser(2, "Leo");
		Leser marvin = new Leser(3, "Marvin");
		System.out.println(buch1);
		System.out.println(buch2);
		System.out.println(buch3);
		System.out.println(kaya);
		System.out.println(leo);
		System.out.println(marvin);
		
		buch1.setVerfuegbar(false);
		System.out.println(buch1.isVerfuegbar());
		
	}
	
	private static void testeBibliothek() {
		System.out.println("=== Bibliothek ===");
		
		Buch buch1 = new Buch("Papertowns","John Green","3120-20X");
		Buch buch2 = new Buch("The Deal","Elle Kennedy", "2123-10X");
		Buch buch3 = new Buch("it", "Steven Kings", "3213-20X");
		Leser kaya = new Leser(1,"Kaya");
		Leser leo = new Leser(2, "Leo");
		Leser marvin = new Leser(3, "Marvin");
		
		Bibliothek bibliothek = new Bibliothek();
		bibliothek.buchHinzufuegen(buch1);
		bibliothek.buchHinzufuegen(buch2);
		bibliothek.buchHinzufuegen(buch3);
		
		bibliothek.leserHinzufuegen(leo);
		bibliothek.leserHinzufuegen(marvin);
		bibliothek.leserHinzufuegen(kaya);
		
		bibliothek.alleBuecherAusgeben();	

		System.out.println(bibliothek.buchSuchenNachIsbn("3120-20X"));
		System.out.println(bibliothek.buchSuchenNachIsbn("2123-10X"));
		System.out.println(bibliothek.buchSuchenNachIsbn("9999"));
		for(Buch buch : bibliothek.buecherSuchenNachTitel("paper")) {
			System.out.println(buch);
		}
		for(Buch buch : bibliothek.buecherSuchenNachTitel("PAPER")) {
			System.out.println(buch);
		}
		for(Buch buch : bibliothek.buecherSuchenNachTitel("deal")) {
			System.out.println(buch);
		}
		for(Buch buch : bibliothek.buecherSuchenNachTitel("t")) {
			System.out.println(buch);
		}
		for(Buch buch : bibliothek.buecherSuchenNachTitel("Minecraft")) {
			System.out.println(buch);
		}
		
		
		System.out.println(bibliothek.buchHinzufuegen(buch1));
		
		bibliothek.alleBuecherAusgeben();
	}
	
	private static void testeAusleihe() {
		System.out.println("=== Ausleihe ===");
		
		Buch buch1 = new Buch("Papertowns","John Green","3120-20X");
		Leser leo = new Leser(2, "Leo");
		Ausleihe ausleihe = new Ausleihe(buch1,leo);
		
		System.out.println(ausleihe.getAusleihdatum());
		System.out.println(ausleihe.getFaelligkeitsdatum());
		System.out.println(ausleihe.getRueckgabedatum());
		System.out.println(ausleihe.istUeberfaellig());
		
	}
	
	private static void testeAusleihfunktion() {
		System.out.println("=== Ausleihfunktion ===");
		Buch buch1 = new Buch("Papertowns","John Green","3120-20X");
		Buch buch2 = new Buch("it", "Steven Kings", "3213-20X");
		Leser kaya = new Leser(1,"Kaya");
		Leser leo = new Leser(2, "Leo");
		
		Bibliothek bibliothek = new Bibliothek();
		bibliothek.buchHinzufuegen(buch1);
		bibliothek.buchHinzufuegen(buch2);
		bibliothek.leserHinzufuegen(leo);
		bibliothek.leserHinzufuegen(kaya);
		
		
		System.out.println(bibliothek.ausleihen("3120-20X",2));
		System.out.println(buch1.isVerfuegbar());

		System.out.println(bibliothek.ausleihen("3120-20X",2));
		System.out.println(bibliothek.ausleihen("3213-20X",5));
		System.out.println(bibliothek.ausleihen("3213-20X",1));
		System.out.println(bibliothek.ausleihen("3222-20X",1));
		
		
	}
	
	private static void testeRueckgabefunktion() {
		System.out.println("=== Rueckgabefunktion ===");
		Buch buch1 = new Buch("Papertowns","John Green","3120-20X");
		Buch buch2 = new Buch("The Deal","Elle Kennedy", "2123-10X");
		Buch buch3 = new Buch("it", "Steven Kings", "3213-20X");
		Buch buch4 = new Buch("Papenburg","Meg Jones","3330-20X");
		
		Leser kaya = new Leser(1,"Kaya");
		Leser leo = new Leser(2, "Leo");
		
		Bibliothek bibliothek = new Bibliothek();
		
		bibliothek.buchHinzufuegen(buch1);
		bibliothek.buchHinzufuegen(buch2);
		bibliothek.buchHinzufuegen(buch3);
		bibliothek.buchHinzufuegen(buch4);
		
		bibliothek.leserHinzufuegen(leo);
		bibliothek.leserHinzufuegen(kaya);
		
		System.out.println(bibliothek.ausleihen("3120-20X", 1));
		System.out.println(bibliothek.ausleihen("2123-10X", 1));
		System.out.println(bibliothek.ausleihen("3213-20X", 1));
		
		System.out.println(bibliothek.ausleihen("3330-20X", 1));

		System.out.println(bibliothek.aktiveAusleihenZaehlen(1));
		
		System.out.println(bibliothek.zurueckgeben("3120-20X"));
		
		System.out.println(buch1.isVerfuegbar());
		
		System.out.println(bibliothek.zurueckgeben("3120-20X"));

		System.out.println(bibliothek.aktiveAusleihenZaehlen(1));
		
		System.out.println(bibliothek.ausleihen("3330-20X", 1));
		
		System.out.println(bibliothek.zurueckgeben("1234"));
		
		System.out.println(bibliothek.ausleihen("3120-20X", 2));
	}

}

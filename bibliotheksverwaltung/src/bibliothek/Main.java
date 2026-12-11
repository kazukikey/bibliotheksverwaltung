package bibliothek;

public class Main {

	public static void main(String[] args) {
		
		Buch buch1 = new Buch("Papertowns","John Green","3120-20X");
		Buch buch2 = new Buch("the deal","Elle Kennedy", "2123-10X");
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
		System.out.print(buch1.isVerfuegbar());
	}

}

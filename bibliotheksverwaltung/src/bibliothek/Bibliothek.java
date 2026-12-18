package bibliothek;

import java.util.ArrayList;
import java.util.List;

public class Bibliothek {
	
	private List<Buch> buecher;
	private List<Leser> leser;
	private List<Ausleihe> ausleihen;
	
	private static final int MAX_AUSLEIHEN = 3;

	
	public Bibliothek() {
		this.buecher = new ArrayList<>();
		this.leser = new ArrayList<>();
		this.ausleihen = new ArrayList<>();
	}

	public boolean buchHinzufuegen(Buch buch) {
		if(buchSuchenNachIsbn(buch.getIsbn()) != null) {
			
			return false;
		}
		this.buecher.add(buch);
		return true;
	}
	
	public void leserHinzufuegen(Leser leser) {
		this.leser.add(leser);
		
	}
	
	public Buch buchSuchenNachIsbn(String isbn) {
		
		for(int i = 0; i < this.buecher.size();i++) {
			String buchIsbn = this.buecher.get(i).getIsbn();
			if(buchIsbn.equals(isbn)) {
				return this.buecher.get(i);
			}
			
		}
		return null;
	}
	
	public List<Buch> buecherSuchenNachTitel(String text){
		List<Buch> gesucht = new ArrayList<>();
		String textKlein = text.toLowerCase();
		for(int i = 0; i < this.buecher.size();i++) {
			Buch buch = this.buecher.get(i);
			if(buch.getTitle().toLowerCase().contains(textKlein)) {
				gesucht.add(buch);
			}
		}
		
		return gesucht;
	}
	
	public void alleBuecherAusgeben() {
		for(Buch buch : this.buecher) {
			System.out.println(buch);
		}
	}
	
	public Leser leserSuchenNachId(int id) {
		for(Leser aktuellerLeser: this.leser) {
			if(aktuellerLeser.getId() == id) {
				return aktuellerLeser;
			}
		}
		return null;
	}
	
	public boolean ausleihen(String isbn, int leserId) {
		
		Buch buch = buchSuchenNachIsbn(isbn);
		Leser leser = leserSuchenNachId(leserId);
		if(buch== null) {
			return false;
		}
		
		
		if(leser == null) {
			return false;
		}
		
		if(buch.isVerfuegbar() == false) {
			return false;
		}
		
		if(aktiveAusleihenZaehlen(leser.getId()) >= MAX_AUSLEIHEN) {
			return false;
		}
		
		Ausleihe ausleihe = new Ausleihe(buch,leser);
		ausleihen.add(ausleihe);
		buch.setVerfuegbar(false);
		
		return true;
	}
	
	public boolean zurueckgeben(String isbn) {
		
		
		for(Ausleihe ausleihe : this.ausleihen) {
			if(ausleihe.getBuch().getIsbn().equals(isbn) && ausleihe.getRueckgabedatum() == null) {
				ausleihe.zurueckgeben();
				
				
				
				return true;
			}
			
		}
		return false;
	}
	
	public int aktiveAusleihenZaehlen(int leserId) {
		int zaehler = 0;
		for (Ausleihe ausleihe : this.ausleihen) {
			if(ausleihe.getLeser().getId() == leserId && ausleihe.getRueckgabedatum() == null) {
				zaehler++;
			}
		}
		return zaehler;
	}
	
	
	
	
	
}

package bibliothek;

import java.util.ArrayList;
import java.util.List;

public class Bibliothek {
	
	private List<Buch> buecher;
	private List<Leser> leser;
	
	
	
	public Bibliothek() {
		this.buecher = new ArrayList<>();
		this.leser = new ArrayList<>();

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
	
	
}

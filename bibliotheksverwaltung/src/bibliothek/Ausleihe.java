package bibliothek;
import java.time.LocalDate;

public class Ausleihe {
	private Buch buch;
	private Leser leser;
	private LocalDate ausleihdatum;
	private LocalDate faelligkeitsdatum;
	private LocalDate rueckgabedatum;
	
	private static final int LEIHFRIST_TAGE = 28;
	
	public Ausleihe(Buch buch, Leser leser) {
	
		this.buch = buch;
		this.leser = leser;
		this.ausleihdatum = LocalDate.now();
		this.rueckgabedatum = null;
		this.faelligkeitsdatum = this.ausleihdatum.plusDays(LEIHFRIST_TAGE);
	}

	public Buch getBuch() {
		return buch;
	}

	public Leser getLeser() {
		return leser;
	}

	public LocalDate getAusleihdatum() {
		return ausleihdatum;
	}

	public LocalDate getFaelligkeitsdatum() {
		return faelligkeitsdatum;
	}

	public LocalDate getRueckgabedatum() {
		return rueckgabedatum;
	}
	
	public boolean istUeberfaellig() {
		if(this.rueckgabedatum == null && LocalDate.now().isAfter(this.faelligkeitsdatum)) {
			return true;
		}
		return false;
	}
	
	public void zurueckgeben() {
		this.rueckgabedatum = LocalDate.now();
		this.buch.setVerfuegbar(true);
	}
	
	

}

package bibliothek;

public class Buch {
	private String titel;
	private String autor;
	private String isbn;
	private boolean verfuegbar;
	
	
	
	
	
	public Buch(String titel, String autor, String isbn) {
		this.titel = titel;
		this.autor = autor;
		this.isbn = isbn;
		this.verfuegbar = true;
		
	}





	public boolean isVerfuegbar() {
		return verfuegbar;
	}



	public String getTitle() {
		return titel;
	}
	





	public String getAutor() {
		return autor;
	}





	public String getIsbn() {
		return isbn;
	}

	
	

	public void setVerfuegbar(boolean verfuegbar) {
		this.verfuegbar = verfuegbar;
	}
	
	

	@Override
	public String toString() {
		return "Buch [title=" + titel + ", autor=" + autor + ", isbn=" + isbn + ", verfuegbar=" + verfuegbar + "]";
	}
	
	
}

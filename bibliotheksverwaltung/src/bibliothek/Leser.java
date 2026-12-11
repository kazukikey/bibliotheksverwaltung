package bibliothek;

public class Leser {
	private final int id;
	private String name;
	
	
	public Leser(int id, String name) {
		
		this.id = id;
		this.name = name;
	}


	public int getId() {
		return id;
	}


	public String getName() {
		return name;
	}


	@Override
	public String toString() {
		return "Leser [id=" + id + ", name=" + name + "]";
	}
	
	
	
	
	

}

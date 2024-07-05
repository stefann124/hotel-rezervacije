package entiteti;
import enumi.*;


public class DodatnaUsluga extends ElementCjenovnika{
	
	
	private Dusluge vrednost;
	
	public DodatnaUsluga(Dusluge vrednost) {
		this.vrednost = vrednost;
	}

	public Dusluge getVrednost() {
		return vrednost;
	}

	public void setVrednost(Dusluge vrednost) {
		this.vrednost = vrednost;
	}
	
	public Dusluge vratiVrednost() {
		return vrednost;
	}
	
	public String toString() {
		return vrednost.toString();
	}
	
}

package enumi;

public enum Dusluge {
	DORUCAK(1),
	RUCAK(2),
	VECERA(3),
	SPA_CENTAR(4),
	BAZEN(5);
	
	
	
	int id = 0;
	
	private Dusluge() {
		
	};
	
	private Dusluge(int i) {
		this.id = i;
	}
	
}

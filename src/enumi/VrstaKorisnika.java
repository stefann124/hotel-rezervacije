package enumi;

public enum VrstaKorisnika{
	GOST(1),
	SOBARICA(2),
	RECEPCIONER(3),
	ADMINISTRATOR(4);
	
	int ID = 1;
	
	private VrstaKorisnika() {
		
	}
	
	private VrstaKorisnika(int ID) {
		this.ID = ID;
	}
	
	
}

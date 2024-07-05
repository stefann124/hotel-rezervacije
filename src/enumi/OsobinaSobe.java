package enumi;

public enum OsobinaSobe {
	KLIMA_UREDJAJ(1),
	BALKON(2),
	TV(3),
	PUSACKA_SOBA(4),
	NEPUSACKA_SOBA(5);
	
	
	int id = 0;
	
	private OsobinaSobe() {

	};
	
	private OsobinaSobe(int i) {
		this.id = i;
	}

}

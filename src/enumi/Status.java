package enumi;

public enum Status{
	NA_CEKANJU(1),
	OTKAZANA(2),
	ODBIJENA(3),
	POTVRDJENA(4);
	
	int id = 0;
	private Status(){
		
	}
	
	private Status(int i) {
		id = i;
	}
	
}

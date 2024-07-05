package enumi;

public enum Pol{
	MUSKO(1),
	ZENSKO(2);
	
	int num = -1;
	
	private Pol() {
		
	}
	
	private Pol(int broj) {
		num = broj;
	}
	
	
	
}

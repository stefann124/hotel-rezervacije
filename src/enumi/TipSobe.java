package enumi;

public enum TipSobe{
	JEDNOKREVETNA(1),
	DVOKREVETNA(2),
	DVOKREVETNA11(3),
	TROKREVETNA3(4),
	TROKREVETNA21(5),
	TROKREVETNA111(6);
	
	int id = 0;
	
	private TipSobe() {};
	private TipSobe(int ID) {
		this.id = ID;
		
	};
	
	private String[] opis = { "Jednokrevetna(1)", "Dvokrevetna(2)", "Dvokrevetna(1+1)",
			"Trokrevetna(3)", "Trokrevetna(2+1)", "Trokrevetna(1+1+1)"};

	@Override
	public String toString() {
		return opis[this.id - 1];
	}

}

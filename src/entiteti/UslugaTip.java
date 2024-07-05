package entiteti;

import enumi.TipSobe;

public class UslugaTip extends ElementCjenovnika {

	TipSobe tipSobe;
	
	public UslugaTip(TipSobe tipSobe) {
		this.tipSobe = tipSobe;
	}
	
	public TipSobe getTipSobe() {
		return tipSobe;
	}
	
	public void setTipSobe(TipSobe tipSobe) {
		this.tipSobe = tipSobe;
	}
	
	
	public String toString() {
		return tipSobe.toString();
	}
	
	public TipSobe vratiVrednost() {
		return tipSobe;
	}
	
}

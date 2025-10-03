package org.unibl.etf.bp.olimpis.enums;

public enum TipTakmicenja {
	individualno("Individualno"),
	u_paru("U paru"),
	timsko("Timsko");
	
	private final String label;
	
	TipTakmicenja(String label){
		this.label = label;
	}
	
	public String getLabel() {
		return label;
	}
	
	public static boolean isValid(String s) {
		for(TipTakmicenja t: TipTakmicenja.values())
			if(t.label.equalsIgnoreCase(s))
				return true;
		
		return false;
	}
	
	public static TipTakmicenja fromLabel(String label) {
		for(TipTakmicenja t: TipTakmicenja.values())
			if(t.getLabel().equalsIgnoreCase(label))
				return t;
		
		throw new IllegalArgumentException("Nepoznat tip takmičenja: " + label);
	}
	
	@Override
	public String toString() {
		return label;
	}
}

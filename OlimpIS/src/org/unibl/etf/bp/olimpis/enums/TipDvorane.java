package org.unibl.etf.bp.olimpis.enums;

public enum TipDvorane {
	postojeca("postojeca"),
	renovirana("renovirana"),
	privremena("privremena"),
	sagradjena_za_OI("sagradjena za OI");
	
	private final String label;
	
	TipDvorane(String label){
		this.label = label;
	}
	
	public String getLabel() {
		return label;
	}
	
	public static boolean isValid(String s) {
		for(TipDvorane t: TipDvorane.values())
			if(t.label.equalsIgnoreCase(s))
				return true;
		
		return false;
	}
	
	public static TipDvorane fromLabel(String label) {
		for(TipDvorane t: TipDvorane.values())
			if(t.getLabel().equalsIgnoreCase(label))
				return t;
		
		throw new IllegalArgumentException("Nepoznat tip dvorane: " + label);
	}
	
	@Override
	public String toString() {
		return label;
	}
}

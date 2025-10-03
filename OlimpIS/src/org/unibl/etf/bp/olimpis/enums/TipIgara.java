package org.unibl.etf.bp.olimpis.enums;

public enum TipIgara {
	Olimpijske_igre("Olimpijske igre"),
	Paraolimpijske_igre("Paraolimpijske igre"),
	Specijalne_olimpijske_igre("Specijalne olimpijske igre"),
	Olimpijske_igre_mladih("Olimpijske igre mladih");
	
	private final String label;
	
	TipIgara(String label){
		this.label = label;
	}
	
	public String getLabel() {
		return label;
	}
	
	public static boolean isValid(String s) {
		for(TipIgara t: TipIgara.values())
			if(t.label.equalsIgnoreCase(s))
				return true;
		
		return false;
	}
	
	public static TipIgara fromLabel(String label) {
		for(TipIgara t: TipIgara.values())
			if(t.getLabel().equalsIgnoreCase(label))
				return t;
		
		throw new IllegalArgumentException("Nepoznat tip igara: " + label);
	}
	
	@Override
	public String toString() {
		return label;
	}
}

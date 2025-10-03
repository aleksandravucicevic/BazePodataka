package org.unibl.etf.bp.olimpis.enums;

public enum Faza {
	kvalifikaciona("kvalifikaciona"),
	grupna("grupna"),
	eliminaciona("eliminaciona"),
	finalna("finalna"),
	za_broznu("za bronzu"),
	repasaz("repasaz"),
	egzibiciona("egzibiciona");
	
	private final String label;
	
	Faza(String label){
		this.label = label;
	}
	
	public String getLabel() {
		return label;
	}
	
	public static boolean isValid(String s) {
		for(Faza t: Faza.values())
			if(t.label.equalsIgnoreCase(s))
				return true;
		
		return false;
	}
	
	public static Faza fromLabel(String label) {
		for(Faza f: Faza.values())
			if(f.getLabel().equalsIgnoreCase(label))
				return f;
		
		throw new IllegalArgumentException("Nepoznata faza: " + label);
	}
	
	@Override
	public String toString() {
		return label;
	}
}

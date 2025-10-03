package org.unibl.etf.bp.olimpis.enums;

public enum Medalja {
	zlatna("zlatna"),
	srebrna("srebrna"),
	bronzana("bronzana"),
	bez_medalje("bez medalje");
	
	private final String label;
	
	Medalja(String label){
		this.label = label;
	}
	
	public String getLabel() {
		return label;
	}
	
	public static boolean isValid(String s) {
		for(Medalja t: Medalja.values())
			if(t.label.equalsIgnoreCase(s))
				return true;
		
		return false;
	}
	
	public static Medalja fromLabel(String label) {
		if(label == null || label.isBlank())
			return Medalja.bez_medalje;
			
		for(Medalja m: Medalja.values())
			if(m.getLabel().equalsIgnoreCase(label))
				return m;
		
		throw new IllegalArgumentException("Nepoznata medalja: " + label);
	}
	
	@Override
	public String toString() {
		return label;
	}
}

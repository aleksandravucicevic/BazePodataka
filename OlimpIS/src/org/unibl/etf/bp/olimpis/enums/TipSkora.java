package org.unibl.etf.bp.olimpis.enums;

public enum TipSkora {
	vrijeme("vrijeme"),
	udaljenost("udaljenost"),
	poeni("poeni"),
	rezultat_meca("rezultat meca"),
	tezina("tezina"),
	broj_udaraca("broj udaraca"),
	rang("rang"),
	kombinovani("kombinovani"),
	drugo("drugo");
	
	private final String label;
	
	TipSkora(String label){
		this.label = label;
	}
	
	public String getLabel() {
		return label;
	}
	
	public static boolean isValid(String s) {
		for(TipSkora t: TipSkora.values())
			if(t.label.equalsIgnoreCase(s))
				return true;
		
		return false;
	}
	
	public static TipSkora fromLabel(String label) {
		for(TipSkora t: TipSkora.values())
			if(t.getLabel().equalsIgnoreCase(label))
				return t;
		
		throw new IllegalArgumentException("Nepoznat tip skora: " + label);
	}
	
	@Override
	public String toString() {
		return label;
	}
}

package org.unibl.etf.bp.olimpis.util;

import org.unibl.etf.bp.olimpis.entity.OlimpijskiKomitet;
import org.unibl.etf.bp.olimpis.enums.TipOK;

public class SessionContext {
	private static final SessionContext instance = new SessionContext();
	
	private OlimpijskiKomitet aktivniOK;
	
	private SessionContext() {

	}
	
	public static SessionContext getInstance() {
		return instance;
	}
	
	public void setAktivniKomitet(OlimpijskiKomitet ok) {
		this.aktivniOK = ok;
	}
	
	public OlimpijskiKomitet getAktivniKomitet() {
		return aktivniOK;
	}
	
	public Integer getIdAktivnogKomiteta() {
		return (aktivniOK != null) ? aktivniOK.getIdKomiteta() : null;
	}
	
	public TipOK getTipAktivnogKomiteta() {
		return (aktivniOK != null) ? aktivniOK.getTip() : null;
	}
	
	public String getImeAktivnogKomiteta() {
		return (aktivniOK != null) ? aktivniOK.getIme() : null;
	}
}

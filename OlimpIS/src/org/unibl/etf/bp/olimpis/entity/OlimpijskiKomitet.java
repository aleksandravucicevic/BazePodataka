package org.unibl.etf.bp.olimpis.entity;

import java.io.Serializable;

import org.unibl.etf.bp.olimpis.enums.TipOK;

@SuppressWarnings("serial")
public class OlimpijskiKomitet implements Serializable {
	
	private Integer idKomiteta;
	private TipOK tip;
	private String ime;
	
	public OlimpijskiKomitet() {
	}

	public OlimpijskiKomitet(Integer idKomiteta, TipOK tip, String ime) {
		super();
		this.idKomiteta = idKomiteta;
		this.tip = tip;
		this.ime = ime;
	}

	public Integer getIdKomiteta() {
		return idKomiteta;
	}

	public void setIdKomiteta(int idKomiteta) {
		this.idKomiteta = idKomiteta;
	}

	public TipOK getTip() {
		return tip;
	}

	public void setTip(TipOK tip) {
		this.tip = tip;
	}

	public String getIme() {
		return ime;
	}

	public void setIme(String ime) {
		this.ime = ime;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + idKomiteta;
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		OlimpijskiKomitet other = (OlimpijskiKomitet) obj;
		if (idKomiteta != other.idKomiteta)
			return false;
		return true;
	}

	@Override
	public String toString() {
		return ime;
	}
	
	public boolean jeMOK() {
		return tip == TipOK.MOK;
	}
}

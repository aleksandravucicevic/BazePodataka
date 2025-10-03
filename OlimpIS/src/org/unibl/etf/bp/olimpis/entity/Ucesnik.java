package org.unibl.etf.bp.olimpis.entity;

import java.io.Serializable;

@SuppressWarnings("serial")
public class Ucesnik implements Serializable {

	private Integer idUcesnika;
	private OlimpijskiKomitet komitet;

	public Ucesnik() {
	}

	public Ucesnik(Integer idUcesnika, OlimpijskiKomitet komitet) {
		super();
		this.idUcesnika = idUcesnika;
		this.komitet = komitet;
	}

	public Integer getIdUcesnika() {
		return idUcesnika;
	}

	public void setIdUcesnika(int idUcesnika) {
		this.idUcesnika = idUcesnika;
	}
	
	public OlimpijskiKomitet getKomitet() {
		return komitet;
	}

	public void setKomitet(OlimpijskiKomitet komitet) {
		this.komitet = komitet;
	}

	
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + idUcesnika;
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
		Ucesnik other = (Ucesnik) obj;
		if (idUcesnika != other.getIdUcesnika())
			return false;
		return true;
	}

	@Override
	public String toString() {
		return komitet.getIme();
	}
}

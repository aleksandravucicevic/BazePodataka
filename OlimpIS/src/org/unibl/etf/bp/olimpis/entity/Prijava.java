package org.unibl.etf.bp.olimpis.entity;

import java.io.Serializable;
import java.sql.Date;

@SuppressWarnings("serial")
public class Prijava implements Serializable {
	
	private Takmicenje takmicenje;
	private Ucesnik ucesnik;
	private Date datumPrijave;

	public Prijava() {
	}

	public Prijava(Takmicenje takmicenje, Ucesnik ucesnik, Date datum) {
		super();
		this.takmicenje = takmicenje;
		this.ucesnik = ucesnik;
		this.datumPrijave = datum;
	}

	public Takmicenje getTakmicenje() {
		return takmicenje;
	}

	public void setTakmicenje(Takmicenje takmicenje) {
		this.takmicenje = takmicenje;
	}

	public Ucesnik getUcesnik() {
		return ucesnik;
	}

	public void setUcesnik(Ucesnik ucesnik) {
		this.ucesnik = ucesnik;
	}

	public Date getDatumPrijave() {
		return datumPrijave;
	}

	public void setDatumPrijave(Date datum) {
		this.datumPrijave = datum;
	}
	
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((takmicenje == null) ? 0 : takmicenje.hashCode());
		result = prime * result + ((ucesnik == null) ? 0 : ucesnik.hashCode());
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
		Prijava other = (Prijava) obj;
		if (takmicenje == null) {
			if (other.takmicenje != null)
				return false;
		} else if (!takmicenje.equals(other.takmicenje))
			return false;
		if (ucesnik == null) {
			if (other.ucesnik != null)
				return false;
		} else if (!ucesnik.equals(other.ucesnik))
			return false;
		return true;
	}

	@Override
	public String toString() {
		return ucesnik + " --- se prijavljuje na --- " + takmicenje + ", datum: " + datumPrijave;
	}

}

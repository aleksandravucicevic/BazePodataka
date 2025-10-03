package org.unibl.etf.bp.olimpis.entity;

import java.io.Serializable;

import org.unibl.etf.bp.olimpis.enums.Faza;

@SuppressWarnings("serial")
public class Runda implements Serializable {
	
	private int redniBroj;
	private Takmicenje takmicenje;
	private Faza faza;
	
	public Runda() {
	}

	public Runda(int redniBroj, Takmicenje takmicenje, Faza faza) {
		super();
		this.redniBroj = redniBroj;
		this.takmicenje = takmicenje;
		this.faza = faza;
	}

	public int getRedniBroj() {
		return redniBroj;
	}

	public void setRedniBroj(int redniBroj) {
		this.redniBroj = redniBroj;
	}

	public Takmicenje getTakmicenje() {
		return takmicenje;
	}

	public void setTakmicenje(Takmicenje takmicenje) {
		this.takmicenje = takmicenje;
	}

	public Faza getFaza() {
		return faza;
	}

	public void setFaza(Faza faza) {
		this.faza = faza;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((takmicenje == null) ? 0 : takmicenje.hashCode());
		result = prime * result + redniBroj;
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
		Runda other = (Runda) obj;
		if (takmicenje == null) {
			if (other.takmicenje != null)
				return false;
		} else if (!takmicenje.equals(other.takmicenje))
			return false;
		if (redniBroj != other.getRedniBroj())
			return false;
		if (faza != other.getFaza())
			return false;
		return true;
	}

	@Override
	public String toString() {
		return takmicenje + ", faza: " + faza + ", redni broj runde: " + redniBroj;
	}
}

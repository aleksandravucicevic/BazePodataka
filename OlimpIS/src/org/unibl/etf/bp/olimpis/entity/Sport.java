package org.unibl.etf.bp.olimpis.entity;

import java.io.Serializable;

@SuppressWarnings("serial")
public class Sport implements Serializable {
	
	private Integer idSporta;
	private String nazivSporta;

	public Sport() {
	}

	public Sport(Integer idSporta, String nazivSporta) {
		super();
		this.idSporta = idSporta;
		this.nazivSporta = nazivSporta;
	}

	public Integer getIdSporta() {
		return idSporta;
	}

	public void setIdSporta(int idSporta) {
		this.idSporta = idSporta;
	}

	public String getNazivSporta() {
		return nazivSporta;
	}

	public void setNazivPredmeta(String nazivSporta) {
		this.nazivSporta = nazivSporta;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + idSporta;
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
		Sport other = (Sport) obj;
		if (idSporta != other.idSporta)
			return false;
		return true;
	}

	@Override
	public String toString() {
		return nazivSporta;
	}
}

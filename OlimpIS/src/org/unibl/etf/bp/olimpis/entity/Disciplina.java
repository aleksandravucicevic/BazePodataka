package org.unibl.etf.bp.olimpis.entity;

import java.io.Serializable;

@SuppressWarnings("serial")
public class Disciplina implements Serializable {
	
	private Sport sport;
	private String nazivDiscipline;

	public Disciplina() {
	}

	public Disciplina(Sport sport, String nazivDiscipline) {
		super();
		this.sport = sport;
		this.nazivDiscipline = nazivDiscipline;
	}

	public Sport getSport() {
		return sport;
	}

	public void setSport(Sport sport) {
		this.sport = sport;
	}

	public String getNazivDiscipline() {
		return nazivDiscipline;
	}

	public void setNazivDiscipline(String nazivDiscipline) {
		this.nazivDiscipline = nazivDiscipline;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((sport == null) ? 0 : sport.hashCode());
		result = prime * result + nazivDiscipline.length();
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
		Disciplina other = (Disciplina) obj;
		if (sport == null) {
			if (other.sport != null)
				return false;
		} else if (!sport.equals(other.sport))
			return false;
		if (nazivDiscipline != other.nazivDiscipline)
			return false;
		return true;
	}

	@Override
	public String toString() {
		return sport + ((nazivDiscipline != null && !nazivDiscipline.isEmpty()) ? " - " + nazivDiscipline : "");
	}
}

package org.unibl.etf.bp.olimpis.entity;

import java.io.Serializable;

import org.unibl.etf.bp.olimpis.enums.Pol;
import org.unibl.etf.bp.olimpis.enums.TipTakmicenja;

@SuppressWarnings("serial")
public class Takmicenje implements Serializable {
	
	private Integer idTakmicenja;
	private OlimpijskeIgre olimpijskeIgre;
	private Disciplina disciplina;
	private Pol pol;
	private TipTakmicenja tipTakmicenja;

	public Takmicenje() {
	}

	public Takmicenje(Integer idTakmicenja, OlimpijskeIgre oi, Disciplina disciplina, Pol pol, TipTakmicenja tipTakmicenja) {
		super();
		this.idTakmicenja = idTakmicenja;
		this.olimpijskeIgre = oi;
		this.disciplina = disciplina;
		this.pol = pol;
		this.tipTakmicenja = tipTakmicenja;
	}

	
	public Integer getIdTakmicenja() {
		return idTakmicenja;
	}

	public void setIdTakmicenja(int idTakmicenja) {
		this.idTakmicenja = idTakmicenja;
	}
	
	public OlimpijskeIgre getOlimpijskeIgre() {
		return olimpijskeIgre;
	}

	public void setOlimpijskeIgre(OlimpijskeIgre olimpijskeIgre) {
		this.olimpijskeIgre = olimpijskeIgre;
	}
	
	public Disciplina getDisciplina() {
		return disciplina;
	}

	public void setDisciplina(Disciplina disciplina) {
		this.disciplina = disciplina;
	}

	public Pol getPol() {
		return pol;
	}

	public void setPol(Pol pol) {
		this.pol = pol;
	}
	
	public TipTakmicenja getTipTakmicenja() {
		return tipTakmicenja;
	}

	public void setTipTakmicenja(TipTakmicenja tipTakmicenja) {
		this.tipTakmicenja = tipTakmicenja;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + idTakmicenja;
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
		Takmicenje other = (Takmicenje) obj;
		if (idTakmicenja != other.idTakmicenja)
			return false;
		return true;
	}

	@Override
	public String toString() {
		return ((disciplina != null && !disciplina.toString().isEmpty()) ? disciplina + " - " : "") + pol.toString() + " - " + tipTakmicenja.toString();
	}
	
}

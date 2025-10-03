package org.unibl.etf.bp.olimpis.entity;

import java.io.Serializable;
import java.sql.*;

import org.unibl.etf.bp.olimpis.enums.Sezona;
import org.unibl.etf.bp.olimpis.enums.TipIgara;

@SuppressWarnings("serial")
public class OlimpijskeIgre implements Serializable {
	
	private Integer idOlimpijskihIgara;
	private int godina;
	private Sezona sezona;
	private TipIgara tip;
	private String drzavaDomacin;
	private Date otvaranje;
	private Date zatvaranje;

	public OlimpijskeIgre() {
	}

	public OlimpijskeIgre(Integer idOlimpijskihIgara, Integer godina, Sezona sezona, TipIgara tip, String drzavaDomacin, Date otvaranje, Date zatvaranje) {
		super();
		this.idOlimpijskihIgara = idOlimpijskihIgara;
		this.godina = godina;
		this.sezona = sezona;
		this.tip = tip;
		this.drzavaDomacin = drzavaDomacin;
		this.otvaranje = otvaranje;
		this.zatvaranje = zatvaranje;
	}

	public Integer getIdOlimpijskihIgara() {
		return idOlimpijskihIgara;
	}

	public void setIdOlimpijskihIgara(Integer idOlimpijskihIgara) {
		this.idOlimpijskihIgara = idOlimpijskihIgara;
	}
	
	public Integer getGodina() {
		return godina;
	}

	public void setGodina(int godina) {
		this.godina = godina;
	}

	public Sezona getSezona() {
		return sezona;
	}

	public void setSezona(Sezona sezona) {
		this.sezona = sezona;
	}
	
	public TipIgara getTip() {
		return tip;
	}

	public void setTip(TipIgara tip) {
		this.tip = tip;
	}
	
	public String getDrzavaDomacin() {
		return drzavaDomacin;
	}

	public void setDrzavaDomacin(String drzavaDomacin) {
		this.drzavaDomacin = drzavaDomacin;
	}
	
	public Date getOtvaranje() {
		return otvaranje;
	}

	public void setOtvaranje(Date otvaranje) {
		this.otvaranje = otvaranje;
	}
	
	public Date getZatvaranje() {
		return zatvaranje;
	}

	public void setZatvaranje(Date zatvaranje) {
		this.zatvaranje = zatvaranje;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((idOlimpijskihIgara == null) ? 0 : idOlimpijskihIgara.hashCode());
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
		OlimpijskeIgre other = (OlimpijskeIgre) obj;
		if (idOlimpijskihIgara == null) {
			if (other.idOlimpijskihIgara != null)
				return false;
		} else if (!idOlimpijskihIgara.equals(other.idOlimpijskihIgara))
			return false;
		return true;
	}

	@Override
	public String toString() {
		return tip + " " + drzavaDomacin + " " + sezona.toString() + " " + godina;
	}
	
}

package org.unibl.etf.bp.olimpis.entity;

import java.io.Serializable;

import org.unibl.etf.bp.olimpis.enums.Medalja;
import org.unibl.etf.bp.olimpis.enums.StatusNastupa;
import org.unibl.etf.bp.olimpis.enums.TipSkora;
import org.unibl.etf.bp.olimpis.enums.VrstaNastupa;

@SuppressWarnings("serial")
public class TakmicarskiNastup implements Serializable {

	private Integer idNastupa;
	private Runda runda;
	private Prijava prijava;
	private VrstaNastupa vrsta;
	private StatusNastupa status;
	private String skor;
	private TipSkora tipSkora;
	private Integer plasman;
	private Medalja medalja;

	public TakmicarskiNastup() {
	}

	public TakmicarskiNastup(Integer idNastupa, Runda runda, Prijava prijava, VrstaNastupa vrsta, StatusNastupa status, String skor, TipSkora tip, int plasman, Medalja medalja) {
		super();
		this.idNastupa = idNastupa;
		this.runda = runda;
		this.prijava = prijava;
		this.vrsta = vrsta;
		this.status = status;
		this.skor = skor;
		this.tipSkora = tip;
		this.plasman = plasman;
		this.medalja = medalja;
	}
	
	public TakmicarskiNastup(Runda runda, Prijava prijava, VrstaNastupa vrsta, StatusNastupa status, String skor, TipSkora tip, int plasman, Medalja medalja) {
		super();
		this.runda = runda;
		this.prijava = prijava;
		this.vrsta = vrsta;
		this.status = status;
		this.skor = skor;
		this.tipSkora = tip;
		this.plasman = plasman;
		this.medalja = medalja;
	}
	
	public Integer getIdNastupa() {
		return idNastupa;
	}

	public void setIdNastupa(Integer idNastupa) {
		this.idNastupa = idNastupa;
	}
	
	public Runda getRunda() {
		return runda;
	}
	
	public void setRunda(Runda runda) {
		this.runda = runda;
	}

	public Prijava getPrijava() {
		return prijava;
	}

	public void setPrijava(Prijava prijava) {
		this.prijava = prijava;
	}

	public VrstaNastupa getVrstaNastupa() {
		return vrsta;
	}

	public void setVrstaNastupa(VrstaNastupa vrsta) {
		this.vrsta = vrsta;
	}
	
	public StatusNastupa getStatus() {
		return status;
	}

	public void setStatus(StatusNastupa status) {
		this.status = status;
	}
	
	public String getSkor() {
		return skor;
	}

	public void setSkor(String skor) {
		this.skor = skor;
	}

	public TipSkora getTipSkora() {
		return tipSkora;
	}

	public void setTipSkora(TipSkora tip) {
		this.tipSkora = tip;
	}
	
	public Integer getPlasman() {
		return plasman;
	}

	public void setPlasman(Integer plasman) {
		this.plasman = plasman;
	}
	
	public Medalja getMedalja() {
		return medalja;
	}

	public void setMedalja(Medalja medalja) {
		this.medalja = medalja;
	}
	
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((runda == null) ? 0 : runda.hashCode());
		result = prime * result + ((prijava == null) ? 0 : prijava.hashCode());
		result = prime * result + idNastupa;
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
		TakmicarskiNastup other = (TakmicarskiNastup) obj;
		if (idNastupa != other.idNastupa)
			return false;
		return true;
	}

	@Override
	public String toString() {
		return "NASTUP:  " + prijava + " --- " + runda;
	}

}

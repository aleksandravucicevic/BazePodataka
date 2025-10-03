package org.unibl.etf.bp.olimpis.entity;

import java.io.Serializable;

import org.unibl.etf.bp.olimpis.enums.TipOK;

@SuppressWarnings("serial")
public class MedjunarodniKomitet extends OlimpijskiKomitet implements Serializable {
	
	private String naziv;
	private String sjediste;
	
	public MedjunarodniKomitet() {
	}

	public MedjunarodniKomitet(int idKomiteta, TipOK tip, String ime, String naziv, String sjediste) {
		super(idKomiteta, tip, ime);
		this.naziv = naziv;
		this.sjediste = sjediste;
	}

	public String getNaziv() {
		return naziv;
	}

	public void setNaziv(String naziv) {
		this.naziv = naziv;
	}

	public String getSjediste(){
		return sjediste;
	}

	public void setSjediste(String sjediste) {
		this.sjediste = sjediste;
	}

	@Override
	public int hashCode() {
		return super.hashCode();
	}

	@Override
	public boolean equals(Object obj) {
		return super.equals(obj);
	}

	@Override
	public String toString() {
		return super.getTip() + ": " + super.toString();
	}
}

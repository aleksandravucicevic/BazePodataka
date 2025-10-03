package org.unibl.etf.bp.olimpis.entity;

import java.io.Serializable;
import java.sql.Date;

import org.unibl.etf.bp.olimpis.enums.PolSportiste;

@SuppressWarnings("serial")
public class Sportista extends Ucesnik implements Serializable {

	private String ime;
	private String prezime;
	private Date datumRodjenja;
	private PolSportiste pol;

	public Sportista() {
	}

	public Sportista(Integer idUcesnika, OlimpijskiKomitet komitet, String ime, String prezime, Date datumRodjenja, PolSportiste pol) {
		super(idUcesnika, komitet);
		this.ime = ime;
		this.prezime = prezime;
		this.datumRodjenja = datumRodjenja;
		this.pol = pol;
	}


	public String getIme() {
		return ime;
	}
	
	public void setIme(String ime) {
		this.ime = ime;
	}

	public String getPrezime() {
		return prezime;
	}

	public void setPrezime(String prezime) {
		this.prezime = prezime;
	}
	
	public Date getDatumRodjenja() {
		return datumRodjenja;
	}

	public void setDatumRodjenja(Date datum) {
		this.datumRodjenja = datum;
	}
	
	public PolSportiste getPol() {
		return pol;
	}

	public void setPol(PolSportiste pol) {
		this.pol = pol;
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
		return ime + " " + prezime + " (" + datumRodjenja + ") - " + super.toString();
	}
}

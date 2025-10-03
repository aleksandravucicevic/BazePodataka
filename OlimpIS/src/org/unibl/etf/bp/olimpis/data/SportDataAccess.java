package org.unibl.etf.bp.olimpis.data;

import java.util.List;

import org.unibl.etf.bp.olimpis.entity.Sport;

public interface SportDataAccess {
	List<Sport> sportovi(String nazivSporta);
	boolean dodajSport(Sport sport);
	boolean azurirajSport(Sport sport);
	boolean obrisiSport(Integer idSporta);
}

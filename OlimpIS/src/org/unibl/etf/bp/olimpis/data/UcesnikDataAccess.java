package org.unibl.etf.bp.olimpis.data;

import java.util.List;
import org.unibl.etf.bp.olimpis.entity.Ucesnik;
import org.unibl.etf.bp.olimpis.enums.PolSportiste;

public interface UcesnikDataAccess {
	List<Ucesnik> ucesnici(String ime, String prezime, Integer godinaRodjenja, PolSportiste pol, boolean prijavljeni, Integer idTakmicenja);
	boolean dodajUcesnika(Ucesnik ucesnik);
	boolean azurirajUcesnika(Ucesnik ucesnik);
	Ucesnik ucesnik(Integer idUcesnika);
	boolean obrisiUcesnika(Integer idUcesnika);
}

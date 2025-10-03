package org.unibl.etf.bp.olimpis.data;

import java.util.List;
import org.unibl.etf.bp.olimpis.entity.Prijava;;

public interface PrijavaDataAccess {
	List<Prijava> prijaveZaTakmicenje(Integer idTakmicenja);
	Prijava prijavaZaTakmicenje(Integer idTakmicenja, Integer idUcesnika);
	boolean dodajPrijavu(Prijava prijava);
	boolean azurirajPrijavu(Prijava prijava);
	boolean obrisiPrijavu(Integer idTakmicenja, Integer idUcesnika);
	
}

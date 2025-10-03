package org.unibl.etf.bp.olimpis.data;

import java.util.List;
import org.unibl.etf.bp.olimpis.entity.TakmicarskiNastup;
import org.unibl.etf.bp.olimpis.enums.Faza;

public interface TakmicarskiNastupDataAccess {
	List<TakmicarskiNastup> nastupi(Integer redniBrojRunde, Faza faza, Integer idTakmicenja);
	boolean dodajTakmicarskiNastup(TakmicarskiNastup nastup);
	boolean azurirajTakmicarskiNastup(TakmicarskiNastup nastup);
	boolean obrisiTakmicarskiNastup(Integer idNastupa);
}

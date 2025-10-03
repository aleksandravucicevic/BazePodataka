package org.unibl.etf.bp.olimpis.data;

import java.util.List;

import org.unibl.etf.bp.olimpis.entity.Runda;
import org.unibl.etf.bp.olimpis.enums.Faza;

public interface RundaDataAccess {
	List<Runda> runde(Integer redniBroj, Integer idTakmicenja, Faza faza);
	Runda runda(Integer redniBroj, Integer idTakmicenja, Faza faza);
	boolean dodajRunda(Runda runda);
	boolean azurirajRunda(Runda stara, Runda nova);
	boolean obrisiRundu(Integer redniBroj, Integer idTakmicenja, Faza faza);
}

package org.unibl.etf.bp.olimpis.data;

import java.util.*;

import org.unibl.etf.bp.olimpis.entity.Takmicenje;
import org.unibl.etf.bp.olimpis.enums.Pol;
import org.unibl.etf.bp.olimpis.enums.TipTakmicenja;

public interface TakmicenjeDataAccess {
	
	List<Takmicenje> takmicenja(Integer IdOlimpijskihIgara, Integer IdSporta, String nazivDiscipline, Pol pol, TipTakmicenja tip);
	Takmicenje takmicenje(Integer idTakmicenja);
	boolean dodajTakmicenje(Takmicenje takmicenje);
	boolean azurirajTakmicenje(Takmicenje takmicenje);
	boolean obrisiTakmicenje(Integer idTakmicenja);
	
}

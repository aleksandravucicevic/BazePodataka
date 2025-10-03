package org.unibl.etf.bp.olimpis.data;

import java.util.*;

import org.unibl.etf.bp.olimpis.entity.OlimpijskeIgre;
import org.unibl.etf.bp.olimpis.enums.Sezona;
import org.unibl.etf.bp.olimpis.enums.TipIgara;

public interface OlimpijskeIgreDataAccess {
	
	List<OlimpijskeIgre> olimpijskeIgre(String drzavaDomacin, Integer godina, Sezona sezona, TipIgara tip);
	boolean dodajOlimpijskeIgre(OlimpijskeIgre olimpijskeIgre);
	boolean azurirajOlimpijskeIgre(OlimpijskeIgre olimpijskeIgre);
	boolean obrisiOlimpijskeIgre(Integer IdOlimpijskihIgara);
	
}

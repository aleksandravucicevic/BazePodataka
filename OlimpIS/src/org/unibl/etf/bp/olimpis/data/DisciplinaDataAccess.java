package org.unibl.etf.bp.olimpis.data;

import java.util.List;

import org.unibl.etf.bp.olimpis.entity.Disciplina;

public interface DisciplinaDataAccess {
	List<Disciplina> discipline(String nazivSporta);
	boolean dodajDisciplinu(Disciplina disciplina);
	boolean azurirajDisciplinu(Disciplina disciplina, String stariNaziv);
	boolean obrisiDisciplinu(Integer idSporta, String nazivDiscipline);
}

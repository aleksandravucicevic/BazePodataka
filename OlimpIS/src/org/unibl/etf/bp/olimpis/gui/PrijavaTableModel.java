package org.unibl.etf.bp.olimpis.gui;

import java.util.List;
import javax.swing.table.AbstractTableModel;

import org.unibl.etf.bp.olimpis.entity.Prijava;
import org.unibl.etf.bp.olimpis.entity.Sportista;

@SuppressWarnings("serial")
public class PrijavaTableModel extends AbstractTableModel {
	
	private List<Prijava> podaci;
	String[] kolone = new String[] { "ID takmicenja", "Olimpijske igre", "Sport", "Disciplina", "Pol", "Tip", "ID ucesnika", "Ime i prezime", "Komitet", "Datum prijave" };

	public PrijavaTableModel(List<Prijava> podaci) {
		setPodaci(podaci);
	}

	public void setPodaci(List<Prijava> podaci) {
		this.podaci = podaci;
	}

	public Prijava getPrijavaAtRow(int rowIndex) {
		return podaci.get(rowIndex);
	}

	@Override
	public int getColumnCount() {
		return kolone.length;
	}

	@Override
	public String getColumnName(int column) {
		return kolone[column];
	}

	@Override
	public int getRowCount() {
		return podaci.size();
	}

	@Override
	public Object getValueAt(int rowIndex, int columnIndex) {
		Prijava red = podaci.get(rowIndex);
		if (columnIndex == 0)
			return red.getTakmicenje().getIdTakmicenja();
		else if (columnIndex == 1)
			return red.getTakmicenje().getOlimpijskeIgre().getGodina() + " " + red.getTakmicenje().getOlimpijskeIgre().getDrzavaDomacin() + " " + red.getTakmicenje().getOlimpijskeIgre().getTip();
		else if (columnIndex == 2)
			return red.getTakmicenje().getDisciplina().getSport().getNazivSporta();
		else if (columnIndex == 3)
			return red.getTakmicenje().getDisciplina().getNazivDiscipline();
		else if (columnIndex == 4)
			return red.getTakmicenje().getPol();
		else if (columnIndex == 5)
			return red.getTakmicenje().getTipTakmicenja();
		else if (columnIndex == 6)
			return red.getUcesnik().getIdUcesnika();
		else if (columnIndex == 7 && red.getUcesnik() instanceof Sportista)
			return ((Sportista) red.getUcesnik()).getIme() + " " + ((Sportista) red.getUcesnik()).getPrezime();
		else if (columnIndex == 8)
			return red.getUcesnik().getKomitet().getIme();
		else if (columnIndex == 9)
			return red.getDatumPrijave();
		else
			return null;
	}

}

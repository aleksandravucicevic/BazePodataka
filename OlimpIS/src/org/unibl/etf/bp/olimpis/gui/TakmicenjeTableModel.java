package org.unibl.etf.bp.olimpis.gui;

import java.util.List;
import javax.swing.table.AbstractTableModel;

import org.unibl.etf.bp.olimpis.entity.Takmicenje;

@SuppressWarnings("serial")
public class TakmicenjeTableModel extends AbstractTableModel {
	
	private List<Takmicenje> podaci;
	String[] kolone = new String[] { "ID takmicenja", "Olimpijske igre", "Sport", "Disciplina", "Pol", "Tip takmičenja" };

	public TakmicenjeTableModel(List<Takmicenje> podaci) {
		setPodaci(podaci);
	}

	public void setPodaci(List<Takmicenje> podaci) {
		this.podaci = podaci;
	}

	public Takmicenje getTakmicenjeAtRow(int rowIndex) {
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
		Takmicenje red = podaci.get(rowIndex);
		if (columnIndex == 0)
			return red.getIdTakmicenja();
		else if (columnIndex == 1)
			return red.getOlimpijskeIgre().getTip() + " " + red.getOlimpijskeIgre().getDrzavaDomacin() 
					+ " " + red.getOlimpijskeIgre().getSezona() + " " + red.getOlimpijskeIgre().getGodina();
		else if (columnIndex == 2)
			return red.getDisciplina().getSport().getNazivSporta();
		else if (columnIndex == 3)
			return red.getDisciplina().getNazivDiscipline();
		else if (columnIndex == 4)
			return red.getPol();
		else if (columnIndex == 5)
			return red.getTipTakmicenja();
		else
			return null;
	}
	
}

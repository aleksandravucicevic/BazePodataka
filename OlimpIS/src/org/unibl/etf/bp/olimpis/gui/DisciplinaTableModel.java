package org.unibl.etf.bp.olimpis.gui;

import java.util.List;
import javax.swing.table.AbstractTableModel;

import org.unibl.etf.bp.olimpis.entity.Disciplina;

@SuppressWarnings("serial")
public class DisciplinaTableModel extends AbstractTableModel {
	
	private List<Disciplina> podaci;
	String[] kolone = new String[] { "Identifikator sporta", "Naziv sporta", "Naziv discipline" };

	public DisciplinaTableModel(List<Disciplina> podaci) {
		setPodaci(podaci);
	}

	public void setPodaci(List<Disciplina> podaci) {
		this.podaci = podaci;
	}

	public Disciplina getDisciplinaAtRow(int rowIndex) {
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
		Disciplina red = podaci.get(rowIndex);
		if (columnIndex == 0)
			return red.getSport().getIdSporta();
		if(columnIndex == 1)
			return red.getSport().getNazivSporta();
		else if (columnIndex == 2)
			return red.getNazivDiscipline();
		else
			return null;
	}
	
}

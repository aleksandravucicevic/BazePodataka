package org.unibl.etf.bp.olimpis.gui;

import java.util.List;
import javax.swing.table.AbstractTableModel;

import org.unibl.etf.bp.olimpis.entity.Sport;

@SuppressWarnings("serial")
public class SportTableModel extends AbstractTableModel {
	
	List<Sport> podaci;
	String[] kolone = new String[] { "Identifikator sporta", "Naziv" };

	public SportTableModel(List<Sport> podaci) {
		setPodaci(podaci);
	}

	public void setPodaci(List<Sport> podaci) {
		this.podaci = podaci;
	}

	public Sport getSportAtRow(int rowIndex) {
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
		Sport red = podaci.get(rowIndex);
		if (columnIndex == 0)
			return red.getIdSporta();
		else if (columnIndex == 1)
			return red.getNazivSporta();
		else
			return null;
	}
	
}

package org.unibl.etf.bp.olimpis.gui;

import java.util.List;
import javax.swing.table.AbstractTableModel;
import org.unibl.etf.bp.olimpis.entity.TakmicarskiNastup;

@SuppressWarnings("serial")
public class TakmicarskiNastupTableModel extends AbstractTableModel {
	
	private List<TakmicarskiNastup> podaci;
	String[] kolone = new String[] { "ID nastupa", "Ucesnik", "Vrsta", "Skor", "Plasman", "Medalja" };

	public TakmicarskiNastupTableModel(List<TakmicarskiNastup> podaci) {
		setPodaci(podaci);
	}

	public void setPodaci(List<TakmicarskiNastup> podaci) {
		this.podaci = podaci;
	}

	public TakmicarskiNastup getTakmicarskiNastupAtRow(int rowIndex) {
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
		TakmicarskiNastup red = podaci.get(rowIndex);
		if (columnIndex == 0)
			return red.getIdNastupa();
		else if (columnIndex == 1)
			return red.getPrijava().getUcesnik();
		else if (columnIndex == 2)
			return red.getVrstaNastupa();
		else if (columnIndex == 3)
			return red.getSkor();
		else if (columnIndex == 4)
			return (red.getPlasman() == null || red.getPlasman() == 0) ? "" : red.getPlasman();
		else if (columnIndex == 5)
			return red.getMedalja();
		else
			return null;
	}

}

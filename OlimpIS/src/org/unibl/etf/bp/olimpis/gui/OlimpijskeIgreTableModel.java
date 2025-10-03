package org.unibl.etf.bp.olimpis.gui;

import java.util.List;
import javax.swing.table.AbstractTableModel;

import org.unibl.etf.bp.olimpis.entity.OlimpijskeIgre;

@SuppressWarnings("serial")
public class OlimpijskeIgreTableModel extends AbstractTableModel {
	
	List<OlimpijskeIgre> podaci;
	String[] kolone = new String[] { "Olimpijske Igre", "Godina", "Sezona", "Tip", "DrzavaDomacin", "Otvaranje", "Zatvaranje" };

	public OlimpijskeIgreTableModel(List<OlimpijskeIgre> podaci) {
		setPodaci(podaci);
	}

	public void setPodaci(List<OlimpijskeIgre> podaci) {
		this.podaci = podaci;
	}

	public OlimpijskeIgre getOlimpijskeIgreAtRow(int rowIndex) {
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
		OlimpijskeIgre red = podaci.get(rowIndex);
		if (columnIndex == 0)
			return red.getIdOlimpijskihIgara();
		else if (columnIndex == 1)
			return red.getGodina();
		else if (columnIndex == 2)
			return red.getSezona();
		else if (columnIndex == 3)
			return red.getTip();
		else if (columnIndex == 4)
			return red.getDrzavaDomacin();
		else if (columnIndex == 5)
			return red.getOtvaranje();
		else if (columnIndex == 6)
			return red.getZatvaranje();
		else
			return null;
	}
	
}

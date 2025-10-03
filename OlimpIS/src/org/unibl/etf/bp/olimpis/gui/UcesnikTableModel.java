package org.unibl.etf.bp.olimpis.gui;

import java.util.List;
import javax.swing.table.AbstractTableModel;
import org.unibl.etf.bp.olimpis.entity.Sportista;
import org.unibl.etf.bp.olimpis.entity.Ucesnik;

@SuppressWarnings("serial")
public class UcesnikTableModel extends AbstractTableModel {
	
	private List<Ucesnik> podaci;
	String[] kolone = new String[] { "Identifikator ucesnika", "Komitet", "Ime", "Prezime", "Datum rođenja", "Pol" };

	public UcesnikTableModel(List<Ucesnik> podaci) {
		setPodaci(podaci);
	}

	public void setPodaci(List<Ucesnik> podaci) {
		this.podaci = podaci;
	}

	public Ucesnik getUcesnikAtRow(int rowIndex) {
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
		Ucesnik red = podaci.get(rowIndex);
		if (columnIndex == 0)
			return red.getIdUcesnika();
		else if (columnIndex == 1)
			return red.getKomitet().getIme();
		else if (columnIndex == 2) {
			if(red instanceof Sportista s)
				return s.getIme();
			else
				return "";
		}
			
		else if (columnIndex == 3) {
			if(red instanceof Sportista s)
				return s.getPrezime();
			else
				return "";
		}
			
		else if (columnIndex == 4) {
			if(red instanceof Sportista s)
				return s.getDatumRodjenja();
			else
				return "";
		}
		
		else if (columnIndex == 5) {
			if(red instanceof Sportista s)
				return s.getPol();
			else
				return "";
		}
		else
			return null;
	}
	
}

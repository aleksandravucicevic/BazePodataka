package org.unibl.etf.bp.olimpis.gui;

import java.util.List;
import javax.swing.table.AbstractTableModel;
import org.unibl.etf.bp.olimpis.entity.Runda;

@SuppressWarnings("serial")
public class RundaTableModel extends AbstractTableModel {
	
	private List<Runda> podaci;
	String[] kolone = new String[] { "ID takmičenja", "Sport", "Disciplina", "Pol", "Tip", "Faza", "Runda" };

	public RundaTableModel(List<Runda> podaci) {
		setPodaci(podaci);
	}

	public void setPodaci(List<Runda> podaci) {
		this.podaci = podaci;
	}

	public Runda getRundaAtRow(int rowIndex) {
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
		Runda red = podaci.get(rowIndex);
		if(columnIndex == 0)
			return red.getTakmicenje().getIdTakmicenja();
		else if (columnIndex == 1)
			return red.getTakmicenje().getDisciplina().getSport().getNazivSporta();
		else if (columnIndex == 2)
			return red.getTakmicenje().getDisciplina().getNazivDiscipline();
		else if (columnIndex == 3)
			return red.getTakmicenje().getPol();
		else if (columnIndex == 4)
			return red.getTakmicenje().getTipTakmicenja();
		else if (columnIndex == 5)
			return red.getFaza();
		else if (columnIndex == 6)
			return red.getRedniBroj();
		else
			return null;
	}
}

package org.unibl.etf.bp.olimpis.gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;

import org.unibl.etf.bp.olimpis.entity.OlimpijskiKomitet;
import org.unibl.etf.bp.olimpis.util.SessionContext;

@SuppressWarnings("serial")
public class KomitetLoginDialog extends JDialog {
	private JComboBox<OlimpijskiKomitet> cbOK;
	private JButton bOK, bCancel;
	private boolean confirmed = false;
	
	public KomitetLoginDialog(Frame owner, List<OlimpijskiKomitet> komiteti) {
		super(owner, "Izbor Olimpijskog komiteta", true);
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		setSize(400, 150);
		setLocationRelativeTo(owner);
		setLayout(new BorderLayout(10, 10));
		
		cbOK = new JComboBox<>(komiteti.toArray(new OlimpijskiKomitet[0]));
		cbOK.setPreferredSize(new Dimension(250, 20));
		
		JPanel centerPanel = new JPanel(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.gridx = 0;
		gbc.gridy = 0;
		gbc.anchor = GridBagConstraints.CENTER;
		gbc.insets = new Insets(5, 5, 5, 5);
		centerPanel.add(new JLabel("Izaberite komitet:"), gbc);
		gbc.gridy = 1;
		centerPanel.add(cbOK, gbc);
		add(centerPanel, BorderLayout.CENTER);
		
		bOK = new JButton("OK");
		bCancel = new JButton("Otkaži");
		
		bOK.addActionListener(e ->{
			OlimpijskiKomitet odabraniOK = (OlimpijskiKomitet) cbOK.getSelectedItem();
			if(odabraniOK != null) {
				SessionContext.getInstance().setAktivniKomitet(odabraniOK);
				confirmed = true;
				dispose();
			}
		});
		
		bCancel.addActionListener(e -> {
			dispose();
		});
		
		JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		buttonPanel.add(bOK);
		buttonPanel.add(bCancel);
		add(buttonPanel, BorderLayout.SOUTH);
	}
	
	
	public boolean isConfirmed() {
		return confirmed;
	}
}

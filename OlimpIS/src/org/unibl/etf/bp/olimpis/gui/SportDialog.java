package org.unibl.etf.bp.olimpis.gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import org.unibl.etf.bp.olimpis.entity.Sport;
import org.unibl.etf.bp.olimpis.util.Utilities;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JTextField;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.WindowEvent;

@SuppressWarnings("serial")
public class SportDialog extends JDialog {
	
	private SportDialog ovaj;
	private boolean izmena;
	private String dialogResult = "Cancel";

	private final JPanel contentPanel = new JPanel();
	private JTextField tfIdSporta;
	private JTextField tfNaziv;

	/**
	 * Create the dialog.
	 */
	public SportDialog() {
		ovaj = this;
		izmena = false;

		initialize();
	}

	public SportDialog(Sport sport) {
		ovaj = this;
		izmena = true;

		initialize();

		tfIdSporta.setText(sport.getIdSporta().toString());
		tfIdSporta.setEditable(false);
		tfNaziv.setText(sport.getNazivSporta());
	}

	public String getDialogResult() {
		return dialogResult;
	}

	private boolean proveriValidnostPolja() {
		if(izmena) {
			if (tfIdSporta.getText().length() == 0) {
				JOptionPane.showMessageDialog(ovaj,"Identifikator sporta nije popunjen!", "Greška", JOptionPane.ERROR_MESSAGE);
			} else if (!(Utilities.tryParseInt(tfIdSporta.getText()))) {
				JOptionPane.showMessageDialog(ovaj, "Identifikator sporta nije pravilno popunjen!", "Greška", JOptionPane.ERROR_MESSAGE);
			}
		} 
		if (tfNaziv.getText().length() == 0) {
			JOptionPane.showMessageDialog(ovaj, "Naziv sporta nije popunjen!", "Greška", JOptionPane.ERROR_MESSAGE);
		} else if (!(Utilities.isTextValid(tfNaziv.getText()))) {
			JOptionPane.showMessageDialog(ovaj, "Naziv sporta nije pravilno popunjen!", "Greška", JOptionPane.ERROR_MESSAGE);
		} else
			return true;
		return false;
	}

	private void initialize() {
		setResizable(false);
		setModalityType(ModalityType.APPLICATION_MODAL);
		setTitle("Fakultet");
		setBounds(100, 100, 360, 175);
		setLocationRelativeTo(null);
		getContentPane().setLayout(new BorderLayout());
		this.contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(this.contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JLabel lblIdSporta = new JLabel("Identifikator sporta:");
			lblIdSporta.setBounds(10, 11, 327, 14);
			contentPanel.add(lblIdSporta);
		}
		{
			this.tfIdSporta = new JTextField();
			this.tfIdSporta.setBounds(10, 25, 327, 20);
			this.tfIdSporta.setColumns(10);
			this.tfIdSporta.setEditable(false);
			contentPanel.add(this.tfIdSporta);
		}
		{
			JLabel lblNaziv = new JLabel("Naziv sporta:");
			lblNaziv.setBounds(10, 59, 327, 14);
			contentPanel.add(lblNaziv);
		}
		{
			this.tfNaziv = new JTextField();
			this.tfNaziv.setBounds(10, 73, 327, 20);
			this.tfNaziv.setColumns(10);
			contentPanel.add(this.tfNaziv);
		}
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				JButton okButton = new JButton("Sačuvati");
				okButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						if (proveriValidnostPolja()) {
							Integer id = izmena ? Integer.parseInt(tfIdSporta.getText()) : null;
							Sport sport = new Sport(id, tfNaziv.getText());
							boolean rezultat;
							if (izmena) {
								rezultat = Utilities.getDataAccessFactory().getSportDataAccess().azurirajSport(sport);
								if (!rezultat)
									JOptionPane.showMessageDialog(ovaj, "Sport nije uspešno ažuriran!", "Poruka", JOptionPane.INFORMATION_MESSAGE);
							} else {
								rezultat = Utilities.getDataAccessFactory().getSportDataAccess().dodajSport(sport);
								if (!rezultat)
									JOptionPane.showMessageDialog(ovaj, "Sport nije uspešno dodan!", "Poruka", JOptionPane.INFORMATION_MESSAGE);
							}
							if (rezultat) {
								dialogResult = e.getActionCommand();
								ovaj.getToolkit().getSystemEventQueue().postEvent(new WindowEvent(ovaj,WindowEvent.WINDOW_CLOSING));
							}

						}
					}
				});
				okButton.setIcon(new ImageIcon(SportDialog.class.getResource(Utilities.IMAGE_RESOURCES_PATH + "Check_14.png")));
				okButton.setActionCommand("OK");
				buttonPane.add(okButton);
				getRootPane().setDefaultButton(okButton);
			}
			{
				JButton cancelButton = new JButton("Otkazati");
				cancelButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						dialogResult = e.getActionCommand();
						ovaj.getToolkit().getSystemEventQueue().postEvent(new WindowEvent(ovaj,WindowEvent.WINDOW_CLOSING));
					}
				});
				cancelButton.setIcon(new ImageIcon(SportDialog.class.getResource(Utilities.IMAGE_RESOURCES_PATH + "Cancel_14.png")));
				cancelButton.setActionCommand("Cancel");
				buttonPane.add(cancelButton);
			}
		}
	}
	
}

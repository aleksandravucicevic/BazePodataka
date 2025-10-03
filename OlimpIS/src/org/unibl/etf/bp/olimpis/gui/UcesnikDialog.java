package org.unibl.etf.bp.olimpis.gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.border.EmptyBorder;

import org.unibl.etf.bp.olimpis.entity.OlimpijskiKomitet;
import org.unibl.etf.bp.olimpis.entity.Sportista;
import org.unibl.etf.bp.olimpis.enums.PolSportiste;
import org.unibl.etf.bp.olimpis.enums.TipOK;
import org.unibl.etf.bp.olimpis.util.SessionContext;
import org.unibl.etf.bp.olimpis.util.Utilities;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.SpinnerDateModel;
import javax.swing.JComboBox;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.WindowEvent;
import java.sql.Date;
import java.util.Calendar;

@SuppressWarnings("serial")
public class UcesnikDialog extends JDialog {
	
	private UcesnikDialog ovaj;
	private boolean izmena;
	private String dialogResult = "Cancel";

	private final JPanel contentPanel = new JPanel();
	private JTextField tfIdUcesnika;
	private JTextField tfIdKomiteta;
	private JComboBox<TipOK> cbTipKomiteta;
	private JTextField tfImeKomiteta;
	private JTextField tfIme;
	private JTextField tfPrezime;
	private JSpinner spDatumRodjenja;
	private JComboBox<PolSportiste> cbPol;

	/**
	 * Create the dialog.
	 */
	public UcesnikDialog() {
		ovaj = this;
		izmena = false;

		initialize();
		
		OlimpijskiKomitet aktivniOK = SessionContext.getInstance().getAktivniKomitet();
		
		tfIdKomiteta.setText(aktivniOK.getIdKomiteta().toString());
		tfIdKomiteta.setEditable(false);
		
		cbTipKomiteta.setSelectedItem(aktivniOK.getTip());
		cbTipKomiteta.setEnabled(false);
		
		tfImeKomiteta.setText(aktivniOK.getIme());
		tfImeKomiteta.setEditable(false);
	}

	public UcesnikDialog(Sportista sportista) {
		ovaj = this;
		izmena = true;

		initialize();

		tfIdUcesnika.setText(Integer.toString(sportista.getIdUcesnika()));
		tfIdUcesnika.setEditable(false);
		tfIdKomiteta.setText(Integer.toString(sportista.getKomitet().getIdKomiteta()));
		tfIdKomiteta.setEditable(false);
		cbTipKomiteta.setSelectedItem(sportista.getKomitet().getTip());
		cbTipKomiteta.setEditable(false);
		cbTipKomiteta.setEnabled(false);
		tfImeKomiteta.setText(sportista.getKomitet().getIme());
		tfImeKomiteta.setEditable(false);
		tfIme.setText(sportista.getIme());
		tfPrezime.setText(sportista.getPrezime());
		spDatumRodjenja.setValue(new java.util.Date(sportista.getDatumRodjenja().getTime()));
		cbPol.setSelectedItem(sportista.getPol());
	}

	public String getDialogResult() {
		return dialogResult;
	}

	private boolean proveriValidnostPolja() {
		if(izmena) {
			if (tfIdUcesnika.getText().length() == 0) {
				JOptionPane.showMessageDialog(ovaj,
						"Identifikator učesnika nije popunjen!", "Greška",
						JOptionPane.ERROR_MESSAGE);
			} else if (!(Utilities.tryParseInt(tfIdUcesnika.getText()))
					|| Integer.valueOf(tfIdUcesnika.getText()) < 1) {
				JOptionPane.showMessageDialog(ovaj,
						"Identifikator učesnika nije pravilno popunjen!", "Greška",
						JOptionPane.ERROR_MESSAGE);
			}
		} 
		
		if (tfIme.getText().length() == 0) {
			JOptionPane.showMessageDialog(ovaj,
					"Ime nije popunjeno!", "Greška",
					JOptionPane.ERROR_MESSAGE);
		} else if (!(Utilities.isTextValid(tfIme.getText()))) {
			JOptionPane.showMessageDialog(ovaj,
					"Ime nije pravilno popunjeno!", "Greška",
					JOptionPane.ERROR_MESSAGE);
		} else if (tfPrezime.getText().length() == 0) {
			JOptionPane.showMessageDialog(ovaj,
					"Prezime nije popunjeno!", "Greška",
					JOptionPane.ERROR_MESSAGE);
		} else if (!(Utilities.isTextValid(tfPrezime.getText()))) {
			JOptionPane.showMessageDialog(ovaj,
					"Prezime nije pravilno popunjeno!", "Greška",
					JOptionPane.ERROR_MESSAGE);
		} else if (spDatumRodjenja.getValue() == null) {
			JOptionPane.showMessageDialog(ovaj,
					"Datum rođenja nije popunjen!", "Greška",
					JOptionPane.ERROR_MESSAGE);
		} else if (cbPol.getSelectedIndex() == -1) {
			JOptionPane.showMessageDialog(ovaj,
					"Pol nije odabran!", "Greška",
					JOptionPane.ERROR_MESSAGE);
		} else
			return true;
		return false;
	}

	
	private void initialize() {
		setResizable(false);
		setModalityType(ModalityType.APPLICATION_MODAL);
		setTitle("Ucesnik");
		setBounds(100, 100, 355, 400);
		setLocationRelativeTo(null);
		getContentPane().setLayout(new BorderLayout());
		this.contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(this.contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JLabel lblIdUcesnika = new JLabel("Identifikator učesnika:");
			lblIdUcesnika.setBounds(10, 11, 327, 14);
			contentPanel.add(lblIdUcesnika);
		}
		{
			this.tfIdUcesnika = new JTextField();
			this.tfIdUcesnika.setColumns(10);
			this.tfIdUcesnika.setBounds(10, 25, 327, 20);
			this.tfIdUcesnika.setEditable(false);
			contentPanel.add(this.tfIdUcesnika);
		}
		{
			JLabel lblIdKomiteta = new JLabel("Identifikator komiteta:");
			lblIdKomiteta.setBounds(10, 51, 327, 14);
			contentPanel.add(lblIdKomiteta);
		}
		{
			this.tfIdKomiteta = new JTextField();
			this.tfIdKomiteta.setColumns(10);
			this.tfIdKomiteta.setBounds(10, 65, 327, 20);
			contentPanel.add(this.tfIdKomiteta);
		}
		{
			JLabel lblTipKomiteta = new JLabel("Tip komiteta:");
			lblTipKomiteta.setBounds(10, 91, 327, 14);
			contentPanel.add(lblTipKomiteta);
		}
		{
			this.cbTipKomiteta = new JComboBox<TipOK>(TipOK.values());
			this.cbTipKomiteta.setBounds(10, 105, 327, 20);
			contentPanel.add(this.cbTipKomiteta);
		}
		{
			JLabel lblImeKomiteta = new JLabel("Naziv komiteta:");
			lblImeKomiteta.setBounds(10, 131, 327, 14);
			contentPanel.add(lblImeKomiteta);
		}
		{
			this.tfImeKomiteta = new JTextField();
			this.tfImeKomiteta.setColumns(10);
			this.tfImeKomiteta.setBounds(10, 145, 327, 20);
			contentPanel.add(this.tfImeKomiteta);
		}
		{
			JLabel lblIme = new JLabel("Ime:");
			lblIme.setBounds(10, 171, 327, 14);
			contentPanel.add(lblIme);
		}
		{
			this.tfIme = new JTextField();
			this.tfIme.setColumns(10);
			this.tfIme.setBounds(10, 185, 327, 20);
			contentPanel.add(this.tfIme);
		}
		{
			JLabel lblPrezime = new JLabel("Prezime:");
			lblPrezime.setBounds(10, 211, 327, 14);
			contentPanel.add(lblPrezime);
		}
		{
			this.tfPrezime = new JTextField();
			this.tfPrezime.setColumns(10);
			this.tfPrezime.setBounds(10, 225, 327, 20);
			contentPanel.add(this.tfPrezime);
		}
		{
			JLabel lblDatumRodjenja = new JLabel("Datum rođenja:");
			lblDatumRodjenja.setBounds(10, 251, 327, 14);
			contentPanel.add(lblDatumRodjenja);
		}
		{	
			SpinnerDateModel model = new SpinnerDateModel(new Date(System.currentTimeMillis()), null, null, Calendar.DAY_OF_MONTH);
			this.spDatumRodjenja = new JSpinner(model);
			
			JSpinner.DateEditor editor = new JSpinner.DateEditor(spDatumRodjenja, "yyyy-MM-dd");
			editor.getTextField().setHorizontalAlignment(JTextField.LEFT);
			spDatumRodjenja.setEditor(editor);
			this.spDatumRodjenja.setBounds(10, 265, 327, 20);
			spDatumRodjenja.setPreferredSize(new Dimension(120, 25));
			contentPanel.add(this.spDatumRodjenja);
		}
		{
			JLabel lblPol = new JLabel("Pol:");
			lblPol.setBounds(10, 291, 327, 14);
			contentPanel.add(lblPol);
		}
		{
			this.cbPol = new JComboBox<PolSportiste>(PolSportiste.values());
			this.cbPol.setBounds(10, 305, 327, 20);
			contentPanel.add(this.cbPol);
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
							Integer id = izmena ? Integer.parseInt(tfIdUcesnika.getText()) : null;
							Date datumRodjenja = Utilities.getSqlDateFromSpinner(spDatumRodjenja);
							Sportista ucesnik = new Sportista(id, new OlimpijskiKomitet(Integer.valueOf(tfIdKomiteta.getText()), (TipOK) cbTipKomiteta.getSelectedItem(), 
									tfImeKomiteta.getText()), tfIme.getText(), tfPrezime.getText(), datumRodjenja, (PolSportiste) cbPol.getSelectedItem());
							boolean rezultat;
							if (izmena) {
								rezultat = Utilities.getDataAccessFactory()
										.getUcesnikDataAccess()
										.azurirajUcesnika(ucesnik);
								if (!rezultat)
									JOptionPane.showMessageDialog(ovaj,
											"Učesnik nije uspešno ažuriran!",
											"Poruka",
											JOptionPane.INFORMATION_MESSAGE);
							} else {
								rezultat = Utilities.getDataAccessFactory()
										.getUcesnikDataAccess().dodajUcesnika(ucesnik);
								if (!rezultat)
									JOptionPane.showMessageDialog(ovaj,
											"Učesnik nije uspešno dodan!",
											"Poruka",
											JOptionPane.INFORMATION_MESSAGE);
							}
							if (rezultat) {
								dialogResult = e.getActionCommand();
								ovaj.getToolkit()
										.getSystemEventQueue()
										.postEvent(
												new WindowEvent(
														ovaj,
														WindowEvent.WINDOW_CLOSING));
							}

						}
					}
				});
				okButton.setIcon(new ImageIcon(UcesnikDialog.class
						.getResource(Utilities.IMAGE_RESOURCES_PATH + "Check_14.png")));
				okButton.setActionCommand("OK");
				buttonPane.add(okButton);
				getRootPane().setDefaultButton(okButton);
			}
			{
				JButton cancelButton = new JButton("Otkazati");
				cancelButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						dialogResult = e.getActionCommand();
						ovaj.getToolkit()
								.getSystemEventQueue()
								.postEvent(
										new WindowEvent(ovaj,
												WindowEvent.WINDOW_CLOSING));
					}
				});
				cancelButton
						.setIcon(new ImageIcon(
								UcesnikDialog.class
										.getResource(Utilities.IMAGE_RESOURCES_PATH + "Cancel_14.png")));
				cancelButton.setActionCommand("Cancel");
				buttonPane.add(cancelButton);
			}
		}
	}
	
}

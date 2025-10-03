package org.unibl.etf.bp.olimpis.gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import org.unibl.etf.bp.olimpis.entity.Prijava;
import org.unibl.etf.bp.olimpis.entity.Takmicenje;
import org.unibl.etf.bp.olimpis.entity.Ucesnik;
import org.unibl.etf.bp.olimpis.util.Utilities;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.ActionEvent;
import java.awt.event.WindowEvent;
import java.sql.Date;
import java.time.LocalDate;

@SuppressWarnings("serial")
public class PrijavaDialog extends JDialog {
	
	private PrijavaDialog ovaj;
	private boolean izmena;
	private String dialogResult = "Cancel";

	private Takmicenje takmicenje;
	private Ucesnik ucesnik;

	private final JPanel contentPanel = new JPanel();
	private JTextField tfIdUcesnika;
	private JTextField tfUcesnik;
	private JButton btnOdaberiUcesnika;
	
	private JTextField tfDatumPrijave;
	
	JButton okButton = new JButton("Sačuvati");

	/**
	 * Create the dialog.
	 * 
	 * @wbp.parser.constructor
	 */	
	public PrijavaDialog(Takmicenje takmicenje) {
		ovaj = this;
		izmena = false;
		this.takmicenje = takmicenje;

		initialize();
		
		this.setTitle("Prijava: " + takmicenje.getDisciplina().getSport() + " " + takmicenje.getDisciplina().getNazivDiscipline());
	}
	
	
	public PrijavaDialog(Prijava prijava) {
		ovaj = this;
		izmena = true;
		this.takmicenje = prijava.getTakmicenje();
		this.ucesnik = prijava.getUcesnik();

		initialize();
		
		this.setTitle("Prijava: " + takmicenje.getDisciplina().getSport() + " " + takmicenje.getDisciplina().getNazivDiscipline());
		
		tfIdUcesnika.setText(String.valueOf(ucesnik.getIdUcesnika()));
		tfUcesnik.setText(ucesnik.toString());
		tfDatumPrijave.setText(prijava.getDatumPrijave().toString());
		tfDatumPrijave.setEnabled(false);
	}

	private void pronadjiUcesnika(boolean tiho) {
		if(izmena)
			return;
			
		tfUcesnik.setText("");
		ucesnik = null;
		if (Utilities.tryParseInt(tfIdUcesnika.getText())) {
			Integer idUcesnika = Integer.parseInt(tfIdUcesnika.getText());
			ucesnik = Utilities.getDataAccessFactory().getUcesnikDataAccess().ucesnik(idUcesnika);
			if (ucesnik != null) {
				tfUcesnik.setText(ucesnik.toString());
				okButton.setEnabled(true);
			} else if (!tiho) {
				JOptionPane.showMessageDialog(ovaj,
						"Učesnik sa datim ID-em nije prijavljen na ovo takmičenje!",
						"Greška", JOptionPane.ERROR_MESSAGE);
				tfIdUcesnika.setText("");
				okButton.setEnabled(false);
			}
		} else if (!tiho)
			JOptionPane.showMessageDialog(ovaj,
					"Identifikator učesnika nije validan!", "Greška",
					JOptionPane.ERROR_MESSAGE);
	}

	public String getDialogResult() {
		return dialogResult;
	}

	private boolean proveriValidnostPolja() {
		if (takmicenje == null) {
			JOptionPane.showMessageDialog(ovaj, "Takmičenje nije odabrano!",
					"Greška", JOptionPane.ERROR_MESSAGE);
			return false;
		} 
		
		if(tfDatumPrijave.getText().trim().isEmpty()) {
			JOptionPane.showMessageDialog(ovaj, "Datum prijave mora biti unesen!", 
					"Greška", JOptionPane.ERROR_MESSAGE);
		} else
			return true;
		
		return false;
	}

	private void initialize() {
		setResizable(false);
		setModalityType(ModalityType.APPLICATION_MODAL);
		setBounds(100, 100, 490, 180);
		setLocationRelativeTo(null);
		getContentPane().setLayout(new BorderLayout());
		this.contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(this.contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JLabel lblUcesnik = new JLabel("Učesnik:");
			lblUcesnik.setBounds(10, 10, 125, 14);
			contentPanel.add(lblUcesnik);
		}
		{
			this.tfIdUcesnika = new JTextField();
			this.tfIdUcesnika.addFocusListener(new FocusAdapter() {
				@Override
				public void focusLost(FocusEvent arg0) {
					pronadjiUcesnika(true);
				}
			});
			this.tfIdUcesnika.addKeyListener(new KeyAdapter() {
				@Override
				public void keyPressed(KeyEvent arg0) {
					if (arg0.getKeyCode() == KeyEvent.VK_ENTER)
						pronadjiUcesnika(false);
				}
			});
			this.tfIdUcesnika.setColumns(10);
			this.tfIdUcesnika.setBounds(10, 28, 80, 20);
			this.tfIdUcesnika.setEditable(false);
			contentPanel.add(this.tfIdUcesnika);
		}
		{
			btnOdaberiUcesnika = new JButton("");
			this.btnOdaberiUcesnika.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent arg0) {
					ovaj.setVisible(false);
					final UcesniciFrame uf = new UcesniciFrame(true);
					uf.addWindowListener(new WindowAdapter() {
						@Override
						public void windowClosing(WindowEvent e) {
							if (uf.getOdabraniUcesnik() != null) {
								Integer idUcesnika = uf.getOdabraniUcesnik().getIdUcesnika();
								tfIdUcesnika.setText(String.valueOf(idUcesnika));
								pronadjiUcesnika(false);
							}
							uf.dispose();
							ovaj.setVisible(true);
							ovaj.toFront();
						}
					});
					uf.setVisible(true);
				}
			});
			this.btnOdaberiUcesnika
					.setIcon(new ImageIcon(PrijavaDialog.class.getResource(Utilities.IMAGE_RESOURCES_PATH + "Lookup_14.png")));
			this.btnOdaberiUcesnika.setBounds(100, 27, 30, 23);
			if(izmena)
				btnOdaberiUcesnika.setEnabled(false);
			
			contentPanel.add(this.btnOdaberiUcesnika);
		}
		{
			this.tfUcesnik = new JTextField();
			this.tfUcesnik.setEditable(false);
			this.tfUcesnik.setColumns(10);
			this.tfUcesnik.setBounds(145, 28, 325, 20);
			contentPanel.add(this.tfUcesnik);
		}
		{
			JLabel lblDatumPrijave = new JLabel("Datum prijave:");
			lblDatumPrijave.setBounds(10, 55, 100, 14);
			contentPanel.add(lblDatumPrijave);
		}
		{
			tfDatumPrijave = new JTextField();
			tfDatumPrijave.setBounds(10, 70, 460, 22);
			tfDatumPrijave.setText(LocalDate.now().toString());
			tfDatumPrijave.setEnabled(false);
			contentPanel.add(tfDatumPrijave);
		}
		{
			JPanel buttonPane = new JPanel();
			buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
			getContentPane().add(buttonPane, BorderLayout.SOUTH);
			{
				okButton = new JButton("Sačuvati");
				okButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						if (proveriValidnostPolja()) {
							Prijava prijava = new Prijava(takmicenje, ucesnik, Date.valueOf(tfDatumPrijave.getText()));
							boolean rezultat;
							
							try {
								if (izmena) {
									rezultat = Utilities.getDataAccessFactory()
											.getPrijavaDataAccess()
											.azurirajPrijavu(prijava);
									if (!rezultat)
										JOptionPane
												.showMessageDialog(
														ovaj,
														"Prijava nije uspešno ažurirana!",
														"Poruka",
														JOptionPane.INFORMATION_MESSAGE);
								} else {
									rezultat = Utilities.getDataAccessFactory()
											.getPrijavaDataAccess()
											.dodajPrijavu(prijava);
									if (!rezultat)
										JOptionPane
												.showMessageDialog(
														ovaj,
														"Prijava nije uspešno dodana!",
														"Poruka",
														JOptionPane.INFORMATION_MESSAGE);
								}
							} catch(RuntimeException ex) {
								JOptionPane.showMessageDialog(
				                        ovaj,
				                        ex.getMessage(),
				                        "Greška",
				                        JOptionPane.ERROR_MESSAGE);
								rezultat = false;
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
				okButton.setIcon(new ImageIcon(PrijavaDialog.class
						.getResource(Utilities.IMAGE_RESOURCES_PATH + "Check_14.png")));
				okButton.setActionCommand("OK");
				buttonPane.add(okButton);
				// getRootPane().setDefaultButton(okButton);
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
								PrijavaDialog.class
										.getResource(Utilities.IMAGE_RESOURCES_PATH + "Cancel_14.png")));
				cancelButton.setActionCommand("Cancel");
				buttonPane.add(cancelButton);
			}
		}
	}
	
}

package org.unibl.etf.bp.olimpis.gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import org.unibl.etf.bp.olimpis.entity.Prijava;
import org.unibl.etf.bp.olimpis.entity.Runda;
import org.unibl.etf.bp.olimpis.entity.TakmicarskiNastup;
import org.unibl.etf.bp.olimpis.entity.Takmicenje;
import org.unibl.etf.bp.olimpis.enums.Faza;
import org.unibl.etf.bp.olimpis.enums.Medalja;
import org.unibl.etf.bp.olimpis.enums.StatusNastupa;
import org.unibl.etf.bp.olimpis.enums.TipSkora;
import org.unibl.etf.bp.olimpis.enums.VrstaNastupa;
import org.unibl.etf.bp.olimpis.util.Utilities;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JComboBox;

import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.ActionEvent;
import java.awt.event.WindowEvent;

@SuppressWarnings("serial")
public class TakmicarskiNastupDialog extends JDialog {
	
	private TakmicarskiNastupDialog ovaj;
	private boolean izmena;
	private String dialogResult = "Cancel";

	private Takmicenje takmicenje;
	private Runda runda;
	private Prijava prijava;

	private final JPanel contentPanel = new JPanel();
	private JTextField tfIdUcesnika;
	private JTextField tfUcesnik;
	private JButton btnOdaberiUcesnika;

	private JTextField tfIdNastupa;
	private JComboBox<VrstaNastupa> cbVrsta;
	private JComboBox<StatusNastupa> cbStatus;
	private JComboBox<TipSkora> cbTipSkora;
	private JTextField tfSkor;
	private JTextField tfPlasman;
	private JComboBox<Medalja> cbMedalja;
	
	JButton okButton = new JButton("Sačuvati");

	/**
	 * Create the dialog.
	 * 
	 * @wbp.parser.constructor
	 */
	public TakmicarskiNastupDialog(Runda runda) {
		ovaj = this;
		izmena = false;
		this.runda = runda;
		this.takmicenje = runda.getTakmicenje();

		initialize();

		this.setTitle("Nastup u rundi: " + runda.getFaza() + " - " + runda.getRedniBroj() 
						+ " - " + runda.getTakmicenje().getDisciplina().getSport().getNazivSporta() 
						+ " " + runda.getTakmicenje().getDisciplina().getNazivDiscipline());
		
		if(runda.getFaza() == Faza.kvalifikaciona || runda.getFaza() == Faza.eliminaciona || runda.getFaza() == Faza.repasaz) {
			tfPlasman.setEditable(false);
			cbMedalja.setEnabled(false);
		}
	}

	public TakmicarskiNastupDialog(TakmicarskiNastup tn) {
		ovaj = this;
		izmena = true;
		this.runda = tn.getRunda();
		this.takmicenje = runda.getTakmicenje();
		this.prijava = tn.getPrijava();

		initialize();

		this.setTitle("Nastup za: " + prijava.getUcesnik());
		tfIdNastupa.setText(Integer.toString(tn.getIdNastupa()));
		tfIdNastupa.setEditable(false);
		tfIdUcesnika.setText(String.valueOf(prijava.getUcesnik().getIdUcesnika()));
		tfUcesnik.setText(prijava.getUcesnik().toString());
		cbVrsta.setSelectedItem(tn.getVrstaNastupa());
		cbStatus.setSelectedItem(tn.getStatus());
		osveziVidljivostPoljaZaRezultat();
		tfSkor.setText(tn.getSkor());
		cbTipSkora.setSelectedItem(tn.getTipSkora());
		if (tn.getPlasman() > 0) 
			tfPlasman.setText(String.valueOf(tn.getPlasman()));
		cbMedalja.setSelectedItem(tn.getMedalja());
		
		if(runda.getFaza() == Faza.kvalifikaciona || runda.getFaza() == Faza.eliminaciona || runda.getFaza() == Faza.repasaz) {
			tfPlasman.setEditable(false);
			cbMedalja.setEnabled(false);
		}
	}

	public String getDialogResult() {
		return dialogResult;
	}

	private boolean proveriValidnostPolja() {
		if (prijava == null) {
			JOptionPane.showMessageDialog(ovaj, "Prijava nije odabrana!",
					"Greška", JOptionPane.ERROR_MESSAGE);
			return false;
		} 
		
		if(izmena) {
			if (tfIdNastupa.getText().length() == 0) {
				JOptionPane.showMessageDialog(ovaj,
						"Identifikator nastupa nije popunjen!", "Greška",
						JOptionPane.ERROR_MESSAGE);
			} else if (!(Utilities.tryParseInt(tfIdNastupa.getText()))
					|| Integer.valueOf(tfIdNastupa.getText()) < 1) {
				JOptionPane.showMessageDialog(ovaj,
						"Identifikator nastupa nije pravilno popunjen!", "Greška",
						JOptionPane.ERROR_MESSAGE);
			}
		}
		
		if (cbVrsta.getSelectedIndex() == -1) {
			JOptionPane.showMessageDialog(ovaj, "Vrsta takmicenja nije odabrana!",
					"Greška", JOptionPane.ERROR_MESSAGE);
		} else if (cbStatus.getSelectedIndex() == -1) {
			JOptionPane.showMessageDialog(ovaj, "Status nastupa nije odabran!",
					"Greška", JOptionPane.ERROR_MESSAGE);
		} else if(tfSkor.isEnabled() && tfSkor.getText().trim().isEmpty()) {
			JOptionPane.showMessageDialog(ovaj, "Skor mora biti unesen!", 
					"Greška", JOptionPane.ERROR_MESSAGE);
		} else if(cbTipSkora.getSelectedItem() == null) {
			JOptionPane.showMessageDialog(ovaj, "Tip skora nije odabran!", 
					"Greška", JOptionPane.ERROR_MESSAGE);
		} else
			return true;
		
		return false;
	}

	private void pronadjiPrijavu(boolean tiho) {
		if(izmena)
			return;
		
		tfUcesnik.setText("");
		prijava = null;
		if (Utilities.tryParseInt(tfIdUcesnika.getText())) {
			Integer idUcesnika = Integer.parseInt(tfIdUcesnika.getText());
			prijava = Utilities.getDataAccessFactory().getPrijavaDataAccess()
					.prijavaZaTakmicenje(takmicenje.getIdTakmicenja(), idUcesnika);
			if (prijava != null) {
				tfUcesnik.setText(prijava.getUcesnik().toString());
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
	
	private void osveziVidljivostPoljaZaRezultat() {
		StatusNastupa status = (StatusNastupa) cbStatus.getSelectedItem();
		boolean rezultatDozvoljen = status == StatusNastupa.odigran;

		tfSkor.setEnabled(rezultatDozvoljen);
		tfPlasman.setEnabled(rezultatDozvoljen);
		cbMedalja.setEnabled(rezultatDozvoljen);
		
		if (!rezultatDozvoljen) {
			tfSkor.setText("");
			tfPlasman.setText("");
			cbMedalja.setSelectedIndex(3);
		}		
	}

	private void initialize() {
		setResizable(false);
		setModalityType(ModalityType.APPLICATION_MODAL);
		setBounds(100, 100, 530, 280);
		setLocationRelativeTo(null);
		getContentPane().setLayout(new BorderLayout());
		this.contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(this.contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JLabel lblUcesnik = new JLabel("Učesnik:");
			lblUcesnik.setBounds(10, 10, 100, 14);
			contentPanel.add(lblUcesnik);
		}
		{
			this.tfIdUcesnika = new JTextField();
			this.tfIdUcesnika.addFocusListener(new FocusAdapter() {
				@Override
				public void focusLost(FocusEvent arg0) {
					pronadjiPrijavu(true);
				}
			});
			this.tfIdUcesnika.addKeyListener(new KeyAdapter() {
				@Override
				public void keyPressed(KeyEvent arg0) {
					if (arg0.getKeyCode() == KeyEvent.VK_ENTER)
						pronadjiPrijavu(false);
				}
			});
			this.tfIdUcesnika.setColumns(10);
			this.tfIdUcesnika.setBounds(10, 28, 50, 20);
			this.tfIdUcesnika.setEditable(false);
			contentPanel.add(this.tfIdUcesnika);
		}
		{
			btnOdaberiUcesnika = new JButton("");
			this.btnOdaberiUcesnika.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent arg0) {
					ovaj.setVisible(false);
					final UcesniciFrame uf = new UcesniciFrame(true, true, takmicenje.getIdTakmicenja());
					uf.addWindowListener(new WindowAdapter() {
						@Override
						public void windowClosing(WindowEvent e) {
							if (uf.getOdabraniUcesnik() != null) {
								Integer idUcesnika = uf.getOdabraniUcesnik().getIdUcesnika();
								tfIdUcesnika.setText(String.valueOf(idUcesnika));
								pronadjiPrijavu(false);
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
					.setIcon(new ImageIcon(TakmicarskiNastupDialog.class.getResource(Utilities.IMAGE_RESOURCES_PATH + "Lookup_14.png")));
			this.btnOdaberiUcesnika.setBounds(65, 27, 30, 23);
			if(izmena)
				this.btnOdaberiUcesnika.setEnabled(false);
			
			contentPanel.add(this.btnOdaberiUcesnika);
		}
		{
			this.tfUcesnik = new JTextField();
			this.tfUcesnik.setEditable(false);
			this.tfUcesnik.setColumns(10);
			this.tfUcesnik.setBounds(100, 28, 400, 20);
			contentPanel.add(this.tfUcesnik);
		}
		{
			JLabel lblVrsta = new JLabel("Vrsta nastupa:");
			lblVrsta.setBounds(10, 55, 125, 14);
			contentPanel.add(lblVrsta);
		}
		{
			cbVrsta = new JComboBox<>(VrstaNastupa.values());
			cbVrsta.setBounds(10, 73, 220, 22);
			cbVrsta.setEnabled(false);
			contentPanel.add(cbVrsta);
		}
		{
			JLabel lblStatus = new JLabel("Status:");
			lblStatus.setBounds(240, 55, 100, 14);
			contentPanel.add(lblStatus);
		}
		{
			cbStatus = new JComboBox<>(StatusNastupa.values());
			cbStatus.setBounds(240, 73, 260, 22);
			contentPanel.add(cbStatus);
		}
		{
			JLabel lblTipSkora = new JLabel("Tip skora:");
			lblTipSkora.setBounds(10, 102, 100, 14);
			contentPanel.add(lblTipSkora);
		}
		{
			cbTipSkora = new JComboBox<>(TipSkora.values());
			cbTipSkora.setBounds(10, 120, 220, 22);
			contentPanel.add(cbTipSkora);
			cbTipSkora.setSelectedItem(TipSkora.poeni);
		}
		{
			JLabel lblSkor = new JLabel("Skor:");
			lblSkor.setBounds(240, 102, 100, 14);
			contentPanel.add(lblSkor);
		}
		{
			tfSkor = new JTextField();
			tfSkor.setBounds(240, 120, 260, 22);
			contentPanel.add(tfSkor);
		}
		{
			JLabel lblPlasman = new JLabel("Plasman:");
			lblPlasman.setBounds(10, 155, 100, 14);
			contentPanel.add(lblPlasman);
		}
		{
			tfPlasman = new JTextField();
			tfPlasman.setBounds(10, 173, 220, 22);
			contentPanel.add(tfPlasman);
		}
		{
			JLabel lblMedalja = new JLabel("Medalja:");
			lblMedalja.setBounds(240, 155, 100, 14);
			contentPanel.add(lblMedalja);
		}
		{
			cbMedalja = new JComboBox<>(Medalja.values());
			cbMedalja.setSelectedIndex(3);
			cbMedalja.setBounds(240, 173, 260, 22);
			contentPanel.add(cbMedalja);
		}
		{
			this.tfIdNastupa = new JTextField();
			this.tfIdNastupa.setColumns(10);
			this.tfIdNastupa.setBounds(240, 228, 210, 22);
			this.tfIdNastupa.setEditable(false);
			this.tfIdNastupa.setVisible(false);
			contentPanel.add(this.tfIdNastupa);
		}
		{
			cbStatus.setSelectedItem(StatusNastupa.odigran);
		}
		{	
			cbStatus.addActionListener(e -> osveziVidljivostPoljaZaRezultat());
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
							Integer id = izmena ? Integer.parseInt(tfIdNastupa.getText()) : null;
							Integer plasman = tfPlasman.getText().trim().isEmpty() ? 0 : Integer.parseInt(tfPlasman.getText());							
							TakmicarskiNastup takmicarskiNastup = new TakmicarskiNastup(id, runda, prijava, (VrstaNastupa) cbVrsta.getSelectedItem(), (StatusNastupa) cbStatus.getSelectedItem(), tfSkor.getText(), (TipSkora) cbTipSkora.getSelectedItem(), plasman, (Medalja) cbMedalja.getSelectedItem());
							boolean rezultat;
							if (izmena) {
								rezultat = Utilities.getDataAccessFactory()
										.getTakmicarskiNastupDataAccess()
										.azurirajTakmicarskiNastup(takmicarskiNastup);
								if (!rezultat)
									JOptionPane
											.showMessageDialog(
													ovaj,
													"Nastup nije uspešno ažuriran!",
													"Poruka",
													JOptionPane.INFORMATION_MESSAGE);
							} else {
								rezultat = Utilities.getDataAccessFactory()
										.getTakmicarskiNastupDataAccess()
										.dodajTakmicarskiNastup(takmicarskiNastup);
								if (!rezultat)
									JOptionPane
											.showMessageDialog(
													ovaj,
													"Nastup nije uspešno dodan!",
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
				okButton.setIcon(new ImageIcon(TakmicarskiNastupDialog.class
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
								TakmicarskiNastupDialog.class
										.getResource(Utilities.IMAGE_RESOURCES_PATH + "Cancel_14.png")));
				cancelButton.setActionCommand("Cancel");
				buttonPane.add(cancelButton);
			}
		}
	}
	
}

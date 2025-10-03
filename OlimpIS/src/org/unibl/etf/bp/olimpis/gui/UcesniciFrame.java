package org.unibl.etf.bp.olimpis.gui;

import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.ScrollPaneConstants;
import javax.swing.border.TitledBorder;

import org.unibl.etf.bp.olimpis.entity.Sportista;
import org.unibl.etf.bp.olimpis.entity.Ucesnik;
import org.unibl.etf.bp.olimpis.util.Utilities;

import javax.swing.JButton;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.WindowEvent;
import java.util.List;

@SuppressWarnings("serial")
public class UcesniciFrame extends JFrame {
	
	private UcesniciFrame ovaj;
	private List<Ucesnik> ucesnici;

	private Ucesnik odabraniUcesnik;
	private boolean prijavljeni;
	private Integer idTakmicenja;
	
	private JPanel contentPane;
	private JPanel panel;
	private JPanel panelPodaci;
	private JPanel panelOpcije;
	private JPanel panelPretraga;
	private JButton btnDodati;
	private JButton btnIzmeniti;
	private JButton btnObrisati;
	private JButton btnPrihvatiti;
	private JLabel lblImeUcesnika;
	private JTextField tfImeUcesnika;
	private JLabel lblPrezimeUcesnika;
	private JTextField tfPrezimeUcesnika;
	private JButton btnPretraziti;
	private JButton btnPrikazatiSve;
	private JScrollPane scrollPane;
	private JTable table;

	/**
	 * Create the frame.
	 */
	public UcesniciFrame(boolean odabirUcesnika) {
		this(odabirUcesnika, false, null);
	}

	public UcesniciFrame(boolean odabirUcesnika, boolean prijavljeni, Integer idTakmicenja) {
		ovaj = this;
		this.prijavljeni = prijavljeni;
		this.idTakmicenja = idTakmicenja;
		ucesnici = Utilities.getDataAccessFactory().getUcesnikDataAccess().ucesnici(null, null, null, null, prijavljeni, idTakmicenja);
		
		initialize();

		if (!odabirUcesnika)
			btnPrihvatiti.setVisible(false);
	}
	
	public Ucesnik getOdabraniUcesnik() {
		return odabraniUcesnik;
	}

	private void osveziTabelu() {
		String ime = null;
		String prezime = null;
		
		if (Utilities.isSearchPatternValid(tfImeUcesnika.getText()))
			ime = tfImeUcesnika.getText();
			
		if (Utilities.isSearchPatternValid(tfPrezimeUcesnika.getText()))
			prezime = tfPrezimeUcesnika.getText();
			
		ucesnici = Utilities.getDataAccessFactory().getUcesnikDataAccess().ucesnici(ime, prezime, null, null, prijavljeni, idTakmicenja);

		UcesnikTableModel ftm = (UcesnikTableModel) table.getModel();
		ftm.setPodaci(ucesnici);
		ftm.fireTableDataChanged();
	}

	private void initialize() {
		setTitle("Ucesnici");
		setBounds(100, 100, 815, 420);
		setLocationRelativeTo(null);
		this.contentPane = new JPanel();
		this.contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		this.contentPane.setLayout(new BorderLayout(0, 0));
		setContentPane(this.contentPane);
		this.contentPane.add(getPanel(), BorderLayout.NORTH);
		this.contentPane.add(getPanelPodaci(), BorderLayout.CENTER);
	}

	private JPanel getPanel() {
		if (panel == null) {
			panel = new JPanel();
			panel.setLayout(new BorderLayout(0, 0));
			panel.add(getPanelOpcije(), BorderLayout.NORTH);
			panel.add(getPanelPretraga(), BorderLayout.SOUTH);
		}
		return panel;
	}

	private JPanel getPanelPodaci() {
		if (panelPodaci == null) {
			panelPodaci = new JPanel();
			panelPodaci.setLayout(new BorderLayout(0, 0));
			panelPodaci.add(getScrollPane(), BorderLayout.CENTER);
		}
		return panelPodaci;
	}

	private JPanel getPanelOpcije() {
		if (panelOpcije == null) {
			panelOpcije = new JPanel();
			panelOpcije.setLayout(null);
			panelOpcije.setPreferredSize(new Dimension(200, 68));
			panelOpcije.add(getBtnDodati());
			panelOpcije.add(getBtnIzmeniti());
			panelOpcije.add(getBtnObrisati());
			panelOpcije.add(getBtnPrihvatiti());
		}
		return panelOpcije;
	}

	private JPanel getPanelPretraga() {
		if (panelPretraga == null) {
			panelPretraga = new JPanel();
			panelPretraga.setBorder(new TitledBorder(null, "Pretraga",
					TitledBorder.LEADING, TitledBorder.TOP, null, null));
			panelPretraga.setLayout(null);
			panelPretraga.setPreferredSize(new Dimension(200, 70));
			panelPretraga.add(getLblImeUcesnika());
			panelPretraga.add(getTfImeUcesnika());
			panelPretraga.add(getLblPrezimeUcesnika());
			panelPretraga.add(getTfPrezimeUcesnika());
			panelPretraga.add(getBtnPretraziti());
			panelPretraga.add(getBtnPrikazatiSve());
		}
		return panelPretraga;
	}

	private JButton getBtnDodati() {
		if (btnDodati == null) {
			btnDodati = new JButton("");
			btnDodati.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent arg0) {
					UcesnikDialog pd = new UcesnikDialog();
					pd.setVisible(true);
					if (pd.getDialogResult().equalsIgnoreCase("OK")) {
						osveziTabelu();
						JOptionPane.showMessageDialog(ovaj,
								"Novi učesnik je uspešno dodan!", "Poruka",
								JOptionPane.INFORMATION_MESSAGE);
					}
				}
			});
			btnDodati.setIcon(new ImageIcon(UcesniciFrame.class
					.getResource(Utilities.IMAGE_RESOURCES_PATH + "Add_32.png")));
			btnDodati.setToolTipText("Dodati novi učesnik");
			btnDodati.setBounds(0, 0, 58, 58);
		}
		return btnDodati;
	}

	private JButton getBtnIzmeniti() {
		if (btnIzmeniti == null) {
			btnIzmeniti = new JButton("");
			btnIzmeniti.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					if (table.getSelectedRow() == -1) {
						JOptionPane.showMessageDialog(ovaj,
								"Učesnik nije odabran!", "Greška",
								JOptionPane.ERROR_MESSAGE);
					} else {
						Ucesnik odabraniUcesnik = ((UcesnikTableModel) table.getModel()).getUcesnikAtRow(table.getSelectedRow());
						if(odabraniUcesnik instanceof Sportista) {
							UcesnikDialog pd = new UcesnikDialog((Sportista) odabraniUcesnik);
							pd.setVisible(true);
							if (pd.getDialogResult().equalsIgnoreCase("OK")) {
								osveziTabelu();
								JOptionPane.showMessageDialog(ovaj, "Učesnik je uspešno ažuriran!", "Poruka", JOptionPane.INFORMATION_MESSAGE);
							}
						} else
							JOptionPane.showMessageDialog(ovaj, "Odabrani učesnik nije sportista! Izmena nije podržana.", "Greška", JOptionPane.ERROR_MESSAGE);
					}
				}
			});
			btnIzmeniti.setIcon(new ImageIcon(UcesniciFrame.class
					.getResource(Utilities.IMAGE_RESOURCES_PATH + "Edit_32.png")));
			btnIzmeniti.setToolTipText("Izmeniti odabranog učesnika");
			btnIzmeniti.setBounds(68, 0, 58, 58);
		}
		return btnIzmeniti;
	}

	private JButton getBtnObrisati() {
		if (btnObrisati == null) {
			btnObrisati = new JButton("");
			btnObrisati.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					if (table.getSelectedRow() == -1) {
						JOptionPane.showMessageDialog(ovaj,
								"Učesnik nije odabran!", "Greška",
								JOptionPane.ERROR_MESSAGE);
					} else {
						Ucesnik odabraniUcesnik = ((UcesnikTableModel) table.getModel()).getUcesnikAtRow(table.getSelectedRow());
						int odabir = JOptionPane
								.showOptionDialog(
										ovaj,
										"Da li ste sigurni da želite obrisati odabranog učesnika?",
										"Potvrda brisanja",
										JOptionPane.YES_NO_OPTION,
										JOptionPane.QUESTION_MESSAGE, null,
										Utilities.YES_NO_OPTIONS,
										Utilities.YES_NO_OPTIONS[1]);
						if (odabir == JOptionPane.YES_OPTION) {
							if (Utilities
									.getDataAccessFactory()
									.getUcesnikDataAccess()
									.obrisiUcesnika(odabraniUcesnik.getIdUcesnika())) {
								osveziTabelu();
								JOptionPane.showMessageDialog(ovaj,
										"Učesnik je uspešno obrisan!",
										"Poruka",
										JOptionPane.INFORMATION_MESSAGE);
							} else
								JOptionPane.showMessageDialog(ovaj,
										"Učesnik nije uspešno obrisan!",
										"Poruka",
										JOptionPane.INFORMATION_MESSAGE);
						}
					}
				}
			});
			btnObrisati.setIcon(new ImageIcon(UcesniciFrame.class
					.getResource(Utilities.IMAGE_RESOURCES_PATH + "Delete_32.png")));
			btnObrisati.setToolTipText("Obrisati odabranog učesnika");
			btnObrisati.setBounds(136, 0, 58, 58);
		}
		return btnObrisati;
	}

	private JButton getBtnPrihvatiti() {
		if (btnPrihvatiti == null) {
			btnPrihvatiti = new JButton("");
			btnPrihvatiti.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					if (table.getSelectedRow() == -1) {
						JOptionPane.showMessageDialog(ovaj,
								"Učesnik nije odabran!", "Greška",
								JOptionPane.ERROR_MESSAGE);
					} else {
						odabraniUcesnik = ((UcesnikTableModel) table.getModel()).getUcesnikAtRow(table.getSelectedRow());
						ovaj.getToolkit().getSystemEventQueue().postEvent(new WindowEvent(ovaj, WindowEvent.WINDOW_CLOSING));
					}
				}
			});
			btnPrihvatiti.setIcon(new ImageIcon(UcesniciFrame.class
					.getResource(Utilities.IMAGE_RESOURCES_PATH + "Check_32.png")));
			btnPrihvatiti.setToolTipText("Prihvatiti odabranog učesnika");
			btnPrihvatiti.setBounds(204, 0, 58, 58);
		}
		return btnPrihvatiti;
	}

	private JLabel getLblImeUcesnika() {
		if (lblImeUcesnika == null) {
			lblImeUcesnika= new JLabel("Ime učesnika:");
			lblImeUcesnika.setBounds(10, 21, 150, 14);
		}
		return lblImeUcesnika;
	}

	private JTextField getTfImeUcesnika() {
		if (tfImeUcesnika == null) {
			tfImeUcesnika = new JTextField();
			tfImeUcesnika.setText("*");
			tfImeUcesnika.addKeyListener(new KeyAdapter() {
				@Override
				public void keyPressed(KeyEvent arg0) {
					if (arg0.getKeyCode() == KeyEvent.VK_ENTER)
						btnPretraziti.doClick();
				}
			});
			tfImeUcesnika.setColumns(10);
			tfImeUcesnika.setBounds(10, 38, 150, 20);
		}
		return tfImeUcesnika;
	}
	
	private JLabel getLblPrezimeUcesnika() {
		if (lblPrezimeUcesnika == null) {
			lblPrezimeUcesnika= new JLabel("Prezime učesnika:");
			lblPrezimeUcesnika.setBounds(170, 21, 150, 14);
		}
		return lblPrezimeUcesnika;
	}

	private JTextField getTfPrezimeUcesnika() {
		if (tfPrezimeUcesnika == null) {
			tfPrezimeUcesnika = new JTextField();
			tfPrezimeUcesnika.setText("*");
			tfPrezimeUcesnika.addKeyListener(new KeyAdapter() {
				@Override
				public void keyPressed(KeyEvent arg0) {
					if (arg0.getKeyCode() == KeyEvent.VK_ENTER)
						btnPretraziti.doClick();
				}
			});
			tfPrezimeUcesnika.setColumns(10);
			tfPrezimeUcesnika.setBounds(170, 38, 150, 20);
		}
		return tfPrezimeUcesnika;
	}

	private JButton getBtnPretraziti() {
		if (btnPretraziti == null) {
			btnPretraziti = new JButton("Pretražiti");
			btnPretraziti.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					if (Utilities.isSearchPatternValid(tfImeUcesnika.getText()))
						osveziTabelu();
					else
						JOptionPane.showMessageDialog(ovaj,
								"Ime nije pravilno popunjeno!",
								"Greška", JOptionPane.ERROR_MESSAGE);
				}
			});
			btnPretraziti.setBounds(545, 35, 100, 25);
		}
		return btnPretraziti;
	}

	private JButton getBtnPrikazatiSve() {
		if (btnPrikazatiSve == null) {
			btnPrikazatiSve = new JButton("Prikazati sve");
			btnPrikazatiSve.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					tfImeUcesnika.setText("*");
					tfPrezimeUcesnika.setText("*");
					osveziTabelu();
				}
			});
			btnPrikazatiSve.setBounds(655, 35, 120, 25);
		}
		return btnPrikazatiSve;
	}

	private JScrollPane getScrollPane() {
		if (scrollPane == null) {
			scrollPane = new JScrollPane();
			scrollPane
					.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
			scrollPane.setViewportView(getTable());
		}
		return scrollPane;
	}

	private JTable getTable() {
		if (table == null) {
			table = new JTable(new UcesnikTableModel(ucesnici));
			table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			table.setFillsViewportHeight(true);
			table.getColumnModel().getColumn(0).setPreferredWidth(70);
			table.getColumnModel().getColumn(1).setPreferredWidth(200);
			table.getColumnModel().getColumn(2).setPreferredWidth(80);
			table.getColumnModel().getColumn(3).setPreferredWidth(80);
			table.getColumnModel().getColumn(4).setPreferredWidth(50);
			table.getColumnModel().getColumn(5).setPreferredWidth(30);
		}
		return table;
	}
	
}

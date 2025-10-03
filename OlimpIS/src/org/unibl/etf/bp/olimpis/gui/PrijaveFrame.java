package org.unibl.etf.bp.olimpis.gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;

import org.unibl.etf.bp.olimpis.entity.Prijava;
import org.unibl.etf.bp.olimpis.entity.Takmicenje;
import org.unibl.etf.bp.olimpis.util.Utilities;

@SuppressWarnings("serial")
public class PrijaveFrame extends JFrame {
	
	private PrijaveFrame ovaj;
	private List<Prijava> prijave;
	
	private Takmicenje takmicenje;

	private JPanel contentPane;
	private JPanel panel;
	private JPanel panelPodaci;
	private JPanel panelOpcije;
	private JPanel panelPretraga;
	private JButton btnDodati;
	private JButton btnIzmeniti;
	private JButton btnObrisati;
	private JLabel lblTakmicenje;
	private JButton btnOdaberiTakmicenje;
	private JTextField tfTakmicenje;
	private JLabel lblOdabranoTakmicenje;
	private JTextField tfOdabranoTakmicenje;
	private JButton btnPretraziti;
	private JScrollPane scrollPane;
	private JTable table;

	/**
	 * Create the frame.
	 */
	public PrijaveFrame() {
		ovaj = this;
		prijave = new ArrayList<Prijava>();

		initialize();
	}
	

	private void osveziTabelu() {
		if (takmicenje == null) {
			JOptionPane.showMessageDialog(this, "Niste odabrali takmičenje!", "Greška", JOptionPane.ERROR_MESSAGE);
			return;
		}
		
		try {
			prijave = Utilities.getDataAccessFactory().getPrijavaDataAccess().prijaveZaTakmicenje(takmicenje.getIdTakmicenja());
			((PrijavaTableModel) table.getModel()).setPodaci(prijave);
			((PrijavaTableModel) table.getModel()).fireTableDataChanged();
		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(this, "Greška pri učitavanju prijava!", "Greška", JOptionPane.ERROR_MESSAGE);
		}
	}

	private void ocistiTabelu() {
	 	prijave = new ArrayList<Prijava>();
	 	
		PrijavaTableModel model = (PrijavaTableModel) table.getModel();
	    model.setPodaci(new ArrayList<>());
	    model.fireTableDataChanged();
	}

	private void initialize() {
		setTitle("Prijave");
		setBounds(100, 100, 1270, 460);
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
			panelOpcije.setPreferredSize(new Dimension(200, 68));
			panelOpcije.setLayout(null);
			panelOpcije.add(getBtnDodati());
			panelOpcije.add(getBtnIzmeniti());
			panelOpcije.add(getBtnObrisati());
		}
		return panelOpcije;
	}

	private JPanel getPanelPretraga() {
		if (panelPretraga == null) {
			panelPretraga = new JPanel();
			panelPretraga.setBorder(new TitledBorder(null, "Pretraga",
					TitledBorder.LEADING, TitledBorder.TOP, null, null));
			panelPretraga.setPreferredSize(new Dimension(200, 70));
			panelPretraga.setLayout(null);
			panelPretraga.add(getLblTakmicenje());
			panelPretraga.add(getTfTakmicenje());
			panelPretraga.add(getLblOdabranoTakmicenje());
			panelPretraga.add(getTfOdabranoTakmicenje());
			panelPretraga.add(getBtnOdaberiTakmicenje());
			panelPretraga.add(getBtnPretraziti());
		}
		return panelPretraga;
	}

	
	private JButton getBtnDodati() {
		if (btnDodati == null) {
			btnDodati = new JButton("");
			btnDodati.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent arg0) {
					if (takmicenje == null) {
						JOptionPane.showMessageDialog(ovaj,
								"Takmičenje nije odabrano!", "Greška",
								JOptionPane.ERROR_MESSAGE);
					} else {
						final PrijavaDialog p = new PrijavaDialog(takmicenje);
						p.addWindowListener(new WindowAdapter() {
							@Override
							public void windowClosing(WindowEvent e) {
								if (p.getDialogResult().equalsIgnoreCase("OK")) {
									osveziTabelu();
									JOptionPane.showMessageDialog(
													ovaj,
													"Prijava je uspešno dodana za odabrano takmičenje!",
													"Poruka",
													JOptionPane.INFORMATION_MESSAGE);
								}
							}
						});
						p.setVisible(true);
					}
				}
			});
			btnDodati.setIcon(new ImageIcon(PrijaveFrame.class
					.getResource(Utilities.IMAGE_RESOURCES_PATH + "Add_32.png")));
			btnDodati.setToolTipText("Dodati novu prijavu za odabrano takmičenje");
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
								"Prijava nije odabrana!", "Greška",
								JOptionPane.ERROR_MESSAGE);
					} else {
						Prijava odabranaPrijava = ((PrijavaTableModel) table
								.getModel())
								.getPrijavaAtRow(table.getSelectedRow());
						final PrijavaDialog p = new PrijavaDialog(odabranaPrijava);
						p.addWindowListener(new WindowAdapter() {
							@Override
							public void windowClosing(WindowEvent e) {
								if (p.getDialogResult()
										.equalsIgnoreCase("OK")) {
									osveziTabelu();
									JOptionPane.showMessageDialog(ovaj,
											"Prijava je uspešno ažurirana!",
											"Poruka",
											JOptionPane.INFORMATION_MESSAGE);
								}
							}
						});
						p.setVisible(true);
					}
				}
			});
			btnIzmeniti.setIcon(new ImageIcon(PrijaveFrame.class
					.getResource(Utilities.IMAGE_RESOURCES_PATH + "Edit_32.png")));
			btnIzmeniti
					.setToolTipText("Izmeniti odabranu prijavu");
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
								"Prijava nije odabrana!", "Greška",
								JOptionPane.ERROR_MESSAGE);
					} else {
						Prijava odabranaPrijava = ((PrijavaTableModel) table
								.getModel())
								.getPrijavaAtRow(table
										.getSelectedRow());
						int odabir = JOptionPane
								.showOptionDialog(
										ovaj,
										"Da li ste sigurni da želite obrisati odabranu prijavu?",
										"Potvrda brisanja",
										JOptionPane.YES_NO_OPTION,
										JOptionPane.QUESTION_MESSAGE, null,
										Utilities.YES_NO_OPTIONS,
										Utilities.YES_NO_OPTIONS[1]);
						if (odabir == JOptionPane.YES_OPTION) {
							if (Utilities
									.getDataAccessFactory()
									.getPrijavaDataAccess()
									.obrisiPrijavu(odabranaPrijava.getTakmicenje().getIdTakmicenja(), odabranaPrijava.getUcesnik().getIdUcesnika())) {
								osveziTabelu();
								JOptionPane
										.showMessageDialog(
												ovaj,
												"Prijava je uspešno obrisana!",
												"Poruka",
												JOptionPane.INFORMATION_MESSAGE);
							} else
								JOptionPane
										.showMessageDialog(
												ovaj,
												"Prijava nije uspešno obrisana!",
												"Poruka",
												JOptionPane.INFORMATION_MESSAGE);
						}
					}
				}
			});
			btnObrisati.setIcon(new ImageIcon(PrijaveFrame.class
					.getResource(Utilities.IMAGE_RESOURCES_PATH + "Delete_32.png")));
			btnObrisati
					.setToolTipText("Obrisati odabranu prijavu sa takmicenja");
			btnObrisati.setBounds(136, 0, 58, 58);
		}
		return btnObrisati;
	}

	private JLabel getLblTakmicenje() {
		if (lblTakmicenje == null) {
			lblTakmicenje = new JLabel("Takmičenje:");
			lblTakmicenje.setBounds(10, 22, 125, 14);
		}
		return lblTakmicenje;
	}
	
	private JTextField getTfTakmicenje() {
		if (tfTakmicenje == null) {
			tfTakmicenje = new JTextField();
			tfTakmicenje.setColumns(10);
			tfTakmicenje.setBounds(10, 39, 125, 20);
			tfTakmicenje.setEditable(false);
		}
		return tfTakmicenje;
	}
	
	private JButton getBtnOdaberiTakmicenje() {
		if (btnOdaberiTakmicenje == null) {
			btnOdaberiTakmicenje = new JButton("");
			btnOdaberiTakmicenje.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					ovaj.setVisible(false);
					final TakmicenjaFrame tf = new TakmicenjaFrame(true);
					tf.addWindowListener(new WindowAdapter() {
						@Override
						public void windowClosing(WindowEvent e) {
							if (tf.getOdabranoTakmicenje() != null) {
								ocistiTabelu();

								takmicenje = tf.getOdabranoTakmicenje();
								tfOdabranoTakmicenje.setText(takmicenje.toString());
							}
							tf.dispose();
							ovaj.setVisible(true);
							ovaj.toFront();
						}
					});
					tf.setVisible(true);
				}
			});
			btnOdaberiTakmicenje.setIcon(new ImageIcon(PrijaveFrame.class
					.getResource(Utilities.IMAGE_RESOURCES_PATH + "Lookup_14.png")));
			btnOdaberiTakmicenje.setBounds(145, 38, 30, 23);
		}
		return btnOdaberiTakmicenje;
	}
	
	private JLabel getLblOdabranoTakmicenje() {
		if (lblOdabranoTakmicenje == null) {
			lblOdabranoTakmicenje = new JLabel("Odabrano takmičenje:");
			lblOdabranoTakmicenje.setBounds(185, 22, 600, 20);
		}
		return lblOdabranoTakmicenje;
	}
	
	private JTextField getTfOdabranoTakmicenje() {
		if (tfOdabranoTakmicenje == null) {
			tfOdabranoTakmicenje = new JTextField();
			tfOdabranoTakmicenje.setEditable(false);
			tfOdabranoTakmicenje.setBounds(185, 39, 600, 20);
			tfOdabranoTakmicenje.setColumns(10);
		}
		return tfOdabranoTakmicenje;
	}
	
	private JButton getBtnPretraziti() {
		if (btnPretraziti == null) {
			btnPretraziti = new JButton("Pretražiti");
			btnPretraziti.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					if (takmicenje == null) {
						JOptionPane.showMessageDialog(ovaj,
								"Takmičenje nije odabrano!", "Greška",
								JOptionPane.ERROR_MESSAGE);
					} else
						osveziTabelu();
				}
			});
			btnPretraziti.setBounds(795, 36, 100, 23);
		}
		return btnPretraziti;
	}

	private JScrollPane getScrollPane() {
		if (scrollPane == null) {
			scrollPane = new JScrollPane();
			scrollPane.setViewportView(getTable());
		}
		return scrollPane;
	}

	private JTable getTable() {
		if (table == null) {
			table = new JTable(new PrijavaTableModel(prijave));
			table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			table.setFillsViewportHeight(true);
			table.getColumnModel().getColumn(0).setPreferredWidth(30);
			table.getColumnModel().getColumn(1).setPreferredWidth(150);
			table.getColumnModel().getColumn(2).setPreferredWidth(50);
			table.getColumnModel().getColumn(3).setPreferredWidth(50);
			table.getColumnModel().getColumn(4).setPreferredWidth(30);
			table.getColumnModel().getColumn(5).setPreferredWidth(50);
			table.getColumnModel().getColumn(6).setPreferredWidth(30);
			table.getColumnModel().getColumn(7).setPreferredWidth(130);
			table.getColumnModel().getColumn(8).setPreferredWidth(250);
			table.getColumnModel().getColumn(9).setPreferredWidth(50);
		}
		return table;
	}
	
}

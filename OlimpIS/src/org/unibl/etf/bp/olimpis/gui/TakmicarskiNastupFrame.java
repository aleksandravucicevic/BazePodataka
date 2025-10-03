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

import org.unibl.etf.bp.olimpis.entity.Runda;
import org.unibl.etf.bp.olimpis.entity.TakmicarskiNastup;
import org.unibl.etf.bp.olimpis.enums.Faza;
import org.unibl.etf.bp.olimpis.util.Utilities;

@SuppressWarnings("serial")
public class TakmicarskiNastupFrame extends JFrame {
	
	private TakmicarskiNastupFrame ovaj;
	private List<TakmicarskiNastup> nastupi;
	
	private Runda runda;

	private JPanel contentPane;
	private JPanel panel;
	private JPanel panelPodaci;
	private JPanel panelOpcije;
	private JPanel panelPretraga;
	private JButton btnDodati;
	private JButton btnIzmeniti;
	private JButton btnObrisati;
	private JLabel lblRunda;
	private JButton btnOdaberiRundu;
	private JTextField tfRunda;
	private JLabel lblOdabranaRunda;
	private JTextField tfOdabranaRunda;
	private JButton btnPretraziti;
	private JScrollPane scrollPane;
	private JTable table;

	/**
	 * Create the frame.
	 */
	public TakmicarskiNastupFrame() {
		ovaj = this;
		nastupi = new ArrayList<TakmicarskiNastup>();

		initialize();
	}
	
	public TakmicarskiNastupFrame(Runda runda) {
		this();
		this.runda = runda;
		osveziTabelu();
		setTitle("Takmičarski nastupi - " + runda);
	}

	private void osveziTabelu() {
		if (runda == null) {
			JOptionPane.showMessageDialog(this, "Niste odabrali rundu!", "Greška", JOptionPane.ERROR_MESSAGE);
			return;
		}
		
		try {
			nastupi = Utilities.getDataAccessFactory().getTakmicarskiNastupDataAccess().nastupi(runda.getRedniBroj(), (Faza) runda.getFaza(), runda.getTakmicenje().getIdTakmicenja());
			((TakmicarskiNastupTableModel) table.getModel()).setPodaci(nastupi);
			((TakmicarskiNastupTableModel) table.getModel()).fireTableDataChanged();
		} catch (Exception e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(this, "Greška pri učitavanju nastupa!", "Greška", JOptionPane.ERROR_MESSAGE);
		}
	}
	

	private void ocistiTabelu() {
	 	nastupi = new ArrayList<TakmicarskiNastup>();
	 	
		TakmicarskiNastupTableModel model = (TakmicarskiNastupTableModel) table.getModel();
	    model.setPodaci(new ArrayList<>());
	    model.fireTableDataChanged();
	}

	private void initialize() {
		setTitle("Takmičarski nastupi");
		setBounds(100, 100, 815, 460);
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
			panelPretraga.add(getLblRunda());
			panelPretraga.add(getTfRunda());
			panelPretraga.add(getLblOdabranaRunda());
			panelPretraga.add(getTfOdabranaRunda());
			panelPretraga.add(getBtnOdaberiRundu());
			panelPretraga.add(getBtnPretraziti());
		}
		return panelPretraga;
	}

	
	private JButton getBtnDodati() {
		if (btnDodati == null) {
			btnDodati = new JButton("");
			btnDodati.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent arg0) {
					if (runda == null) {
						JOptionPane.showMessageDialog(ovaj,
								"Runda nije odabrana!", "Greška",
								JOptionPane.ERROR_MESSAGE);
					} else {
						final TakmicarskiNastupDialog tn = new TakmicarskiNastupDialog(runda);
						tn.addWindowListener(new WindowAdapter() {
							@Override
							public void windowClosing(WindowEvent e) {
								if (tn.getDialogResult().equalsIgnoreCase("OK")) {
									osveziTabelu();
									JOptionPane.showMessageDialog(
													ovaj,
													"Nastup je uspešno dodan za odabranu rundu takmičenja!",
													"Poruka",
													JOptionPane.INFORMATION_MESSAGE);
								}
							}
						});
						tn.setVisible(true);
					}
				}
			});
			btnDodati.setIcon(new ImageIcon(TakmicarskiNastupFrame.class
					.getResource(Utilities.IMAGE_RESOURCES_PATH + "Add_32.png")));
			btnDodati.setToolTipText("Dodati novi nastup za odabranu rundu takmičenja");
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
								"Nastup nije odabran!", "Greška",
								JOptionPane.ERROR_MESSAGE);
					} else {
						TakmicarskiNastup odabraniTN = ((TakmicarskiNastupTableModel) table
								.getModel())
								.getTakmicarskiNastupAtRow(table
										.getSelectedRow());
						final TakmicarskiNastupDialog tn = new TakmicarskiNastupDialog(odabraniTN);
						tn.addWindowListener(new WindowAdapter() {
							@Override
							public void windowClosing(WindowEvent e) {
								if (tn.getDialogResult()
										.equalsIgnoreCase("OK")) {
									osveziTabelu();
									JOptionPane.showMessageDialog(ovaj,
											"Takmičarski nastup je uspešno ažuriran!",
											"Poruka",
											JOptionPane.INFORMATION_MESSAGE);
								}
							}
						});
						tn.setVisible(true);
					}
				}
			});
			btnIzmeniti.setIcon(new ImageIcon(TakmicarskiNastupFrame.class
					.getResource(Utilities.IMAGE_RESOURCES_PATH + "Edit_32.png")));
			btnIzmeniti
					.setToolTipText("Izmeniti odabrani nastup");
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
								"Nastup nije odabran!", "Greška",
								JOptionPane.ERROR_MESSAGE);
					} else {
						TakmicarskiNastup odabraniTN = ((TakmicarskiNastupTableModel) table
								.getModel())
								.getTakmicarskiNastupAtRow(table
										.getSelectedRow());
						int odabir = JOptionPane
								.showOptionDialog(
										ovaj,
										"Da li ste sigurni da želite obrisati odabrani nastup?",
										"Potvrda brisanja",
										JOptionPane.YES_NO_OPTION,
										JOptionPane.QUESTION_MESSAGE, null,
										Utilities.YES_NO_OPTIONS,
										Utilities.YES_NO_OPTIONS[1]);
						if (odabir == JOptionPane.YES_OPTION) {
							if (Utilities
									.getDataAccessFactory()
									.getTakmicarskiNastupDataAccess()
									.obrisiTakmicarskiNastup(odabraniTN.getIdNastupa())) {
								osveziTabelu();
								JOptionPane
										.showMessageDialog(
												ovaj,
												"Nastup je uspešno obrisan!",
												"Poruka",
												JOptionPane.INFORMATION_MESSAGE);
							} else
								JOptionPane
										.showMessageDialog(
												ovaj,
												"Nastup nije uspešno obrisan!",
												"Poruka",
												JOptionPane.INFORMATION_MESSAGE);
						}
					}
				}
			});
			btnObrisati.setIcon(new ImageIcon(TakmicarskiNastupFrame.class
					.getResource(Utilities.IMAGE_RESOURCES_PATH + "Delete_32.png")));
			btnObrisati
					.setToolTipText("Obrisati odabrani nastup sa takmicenja");
			btnObrisati.setBounds(136, 0, 58, 58);
		}
		return btnObrisati;
	}

	private JLabel getLblRunda() {
		if (lblRunda == null) {
			lblRunda = new JLabel("Runda:");
			lblRunda.setBounds(10, 22, 65, 14);
		}
		return lblRunda;
	}
	
	private JTextField getTfRunda() {
		if (tfRunda == null) {
			tfRunda = new JTextField();
			tfRunda.setColumns(10);
			tfRunda.setBounds(10, 39, 65, 20);
			tfRunda.setEditable(false);
		}
		return tfRunda;
	}
	
	private JButton getBtnOdaberiRundu() {
		if (btnOdaberiRundu == null) {
			btnOdaberiRundu = new JButton("");
			btnOdaberiRundu.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					ovaj.setVisible(false);
					final RundaFrame spf = new RundaFrame(true);
					spf.addWindowListener(new WindowAdapter() {
						@Override
						public void windowClosing(WindowEvent e) {
							if (spf.getOdabranaRunda() != null) {
								ocistiTabelu();

								runda = spf.getOdabranaRunda();
								tfOdabranaRunda.setText(runda.toString());
							}
							spf.dispose();
							ovaj.setVisible(true);
							ovaj.toFront();
						}
					});
					spf.setVisible(true);
				}
			});
			btnOdaberiRundu.setIcon(new ImageIcon(TakmicarskiNastupFrame.class
					.getResource(Utilities.IMAGE_RESOURCES_PATH + "Lookup_14.png")));
			btnOdaberiRundu.setBounds(85, 38, 30, 23);
		}
		return btnOdaberiRundu;
	}
	
	private JLabel getLblOdabranaRunda() {
		if (lblOdabranaRunda == null) {
			lblOdabranaRunda = new JLabel("Odabrana runda:");
			lblOdabranaRunda.setBounds(125, 22, 530, 20);
		}
		return lblOdabranaRunda;
	}
	
	private JTextField getTfOdabranaRunda() {
		if (tfOdabranaRunda == null) {
			tfOdabranaRunda = new JTextField();
			tfOdabranaRunda.setEditable(false);
			tfOdabranaRunda.setBounds(125, 39, 530, 20);
			tfOdabranaRunda.setColumns(10);
		}
		return tfOdabranaRunda;
	}
	
	private JButton getBtnPretraziti() {
		if (btnPretraziti == null) {
			btnPretraziti = new JButton("Pretražiti");
			btnPretraziti.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					if (runda == null) {
						JOptionPane.showMessageDialog(ovaj,
								"Runda nije odabrana!", "Greška",
								JOptionPane.ERROR_MESSAGE);
					} else
						osveziTabelu();
				}
			});
			btnPretraziti.setBounds(675, 36, 100, 23);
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
			table = new JTable(new TakmicarskiNastupTableModel(nastupi));
			table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			table.setFillsViewportHeight(true);
			table.getColumnModel().getColumn(0).setPreferredWidth(20);
			table.getColumnModel().getColumn(1).setPreferredWidth(320);
			table.getColumnModel().getColumn(2).setPreferredWidth(30);
			table.getColumnModel().getColumn(3).setPreferredWidth(50);
			table.getColumnModel().getColumn(4).setPreferredWidth(30);
			table.getColumnModel().getColumn(5).setPreferredWidth(20);
		}
		return table;
	}
	
}

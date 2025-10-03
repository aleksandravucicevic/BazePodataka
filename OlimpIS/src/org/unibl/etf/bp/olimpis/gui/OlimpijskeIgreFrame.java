package org.unibl.etf.bp.olimpis.gui;

import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.ImageIcon;
import javax.swing.border.TitledBorder;

import org.unibl.etf.bp.olimpis.entity.OlimpijskeIgre;
import org.unibl.etf.bp.olimpis.enums.Sezona;
import org.unibl.etf.bp.olimpis.enums.TipIgara;
import org.unibl.etf.bp.olimpis.util.Utilities;

import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.ScrollPaneConstants;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.List;

@SuppressWarnings("serial")
public class OlimpijskeIgreFrame extends JFrame {
	
	private OlimpijskeIgreFrame ovaj;
	private List<OlimpijskeIgre> olimpijskeIgre;

	private JPanel contentPane;
	private JPanel panel;
	private JPanel panelPodaci;
	private JPanel panelOpcije;
	private JPanel panelPretraga;
	private JButton btnDodati;
	private JButton btnIzmeniti;
	private JButton btnObrisati;
	private JLabel lblDrzavaDomacin;
	private JTextField tfDrzavaDomacin;
	private JLabel lblGodina;
	private JTextField tfGodina;
	private JLabel lblSezona;
	private JComboBox<Sezona> cbSezona;
	private JLabel lblTip;
	private JComboBox<TipIgara> cbTip;
	private JButton btnPretraziti;
	private JButton btnPrikazatiSve;
	private JScrollPane scrollPane;
	private JTable table;

	/**
	 * Create the frame.
	 */
	public OlimpijskeIgreFrame() {
		ovaj = this;
		olimpijskeIgre = Utilities.getDataAccessFactory().getOlimpijskeIgreDataAccess().olimpijskeIgre("*", null, null, null);

		initialize();
	}

	private void osveziTabelu() {
		String drzava = tfDrzavaDomacin.getText().trim();
		Integer godina = null;
		try {
			if(!tfGodina.getText().isEmpty()) {
				if(!"*".equals(tfGodina.getText().trim()))
					godina = Integer.parseInt(tfGodina.getText().trim());	
			}
		} catch(NumberFormatException e) {
			JOptionPane.showMessageDialog(this, "Godina nije validna!", "Greška", JOptionPane.ERROR_MESSAGE);
			return;
		}
		
		Sezona sezona = (Sezona) cbSezona.getSelectedItem();
		TipIgara tip = (TipIgara) cbTip.getSelectedItem();
		
		olimpijskeIgre = Utilities.getDataAccessFactory().getOlimpijskeIgreDataAccess().olimpijskeIgre(drzava, godina, sezona, tip);

		OlimpijskeIgreTableModel ftm = (OlimpijskeIgreTableModel) table.getModel();
		ftm.setPodaci(olimpijskeIgre);
		ftm.fireTableDataChanged();
	}

	private void initialize() {
		setTitle("Olimpijske igre");
		setBounds(100, 100, 815, 420);
		setLocationRelativeTo(null);
		this.contentPane = new JPanel();
		this.contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(this.contentPane);
		this.contentPane.setLayout(new BorderLayout(0, 0));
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
			panelPretraga.add(getLblDrzavaDomacin());
			panelPretraga.add(getTfDrzavaDomacin());
			panelPretraga.add(getLblGodina());
			panelPretraga.add(getTfGodina());
			panelPretraga.add(getLblSezona());
			panelPretraga.add(getCbSezona());
			panelPretraga.add(getLblTip());
			panelPretraga.add(getCbTip());
			panelPretraga.add(getBtnPretraziti());
			panelPretraga.add(getBtnPrikazatiSve());
		}
		return panelPretraga;
	}

	private JButton getBtnDodati() {
		if (btnDodati == null) {
			btnDodati = new JButton("");
			btnDodati.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					OlimpijskeIgreDialog fd = new OlimpijskeIgreDialog();
					fd.setVisible(true);
					if (fd.getDialogResult().equalsIgnoreCase("OK")) {
						osveziTabelu();
						JOptionPane.showMessageDialog(ovaj,
								"Nove Olimpijske igre su uspešno dodane!", "Poruka",
								JOptionPane.INFORMATION_MESSAGE);
					}
				}
			});
			btnDodati.setToolTipText("Dodati nove Olimpijske igre");
			btnDodati.setIcon(new ImageIcon(OlimpijskeIgreFrame.class
					.getResource(Utilities.IMAGE_RESOURCES_PATH + "Add_32.png")));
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
								"Olimpijske igre nisu odabrane!", "Greška",
								JOptionPane.ERROR_MESSAGE);
					} else {
						OlimpijskeIgre odabraneOI= ((OlimpijskeIgreTableModel) table
								.getModel()).getOlimpijskeIgreAtRow(table
								.getSelectedRow());
						OlimpijskeIgreDialog fd = new OlimpijskeIgreDialog(odabraneOI);
						fd.setVisible(true);
						if (fd.getDialogResult().equalsIgnoreCase("OK")) {
							osveziTabelu();
							JOptionPane.showMessageDialog(ovaj,
									"Olimpijske igre su uspešno ažurirane!", "Poruka",
									JOptionPane.INFORMATION_MESSAGE);
						}
					}
				}
			});
			btnIzmeniti.setToolTipText("Izmeniti odabrane Olimpijske igre");
			btnIzmeniti.setIcon(new ImageIcon(OlimpijskeIgreFrame.class
					.getResource(Utilities.IMAGE_RESOURCES_PATH + "Edit_32.png")));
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
						JOptionPane.showMessageDialog(ovaj, "Olimpijske igre nisu odabrane!", "Greška", JOptionPane.ERROR_MESSAGE);
					} else {
						OlimpijskeIgre odabraneOI = ((OlimpijskeIgreTableModel) table
								.getModel()).getOlimpijskeIgreAtRow(table
								.getSelectedRow());
						int odabir = JOptionPane
								.showOptionDialog(
										ovaj,
										"Da li ste sigurni da želite obrisati odabrane Olimpijske igre?",
										"Potvrda brisanja",
										JOptionPane.YES_NO_OPTION,
										JOptionPane.QUESTION_MESSAGE, null,
										Utilities.YES_NO_OPTIONS,
										Utilities.YES_NO_OPTIONS[1]);
						if (odabir == JOptionPane.YES_OPTION) {
							if (Utilities.getDataAccessFactory().getOlimpijskeIgreDataAccess().obrisiOlimpijskeIgre(odabraneOI.getIdOlimpijskihIgara())) {
								osveziTabelu();
								JOptionPane.showMessageDialog(ovaj, "Olimpijske igre su uspešno obrisane!", "Poruka", JOptionPane.INFORMATION_MESSAGE);
							} else
								JOptionPane.showMessageDialog(ovaj, "Olimpijske igre nisu uspešno obrisane!", "Poruka", JOptionPane.INFORMATION_MESSAGE);
						}
					}
				}
			});
			btnObrisati.setToolTipText("Obrisati odabrane Olimpijske igre");
			btnObrisati.setIcon(new ImageIcon(OlimpijskeIgreFrame.class
					.getResource(Utilities.IMAGE_RESOURCES_PATH + "Delete_32.png")));
			btnObrisati.setBounds(136, 0, 58, 58);
		}
		return btnObrisati;
	}

	private JLabel getLblDrzavaDomacin() {
		if (lblDrzavaDomacin == null) {
			lblDrzavaDomacin = new JLabel("Domaćin:");
			lblDrzavaDomacin.setBounds(10, 20, 150, 14);
		}
		return lblDrzavaDomacin;
	}

	private JTextField getTfDrzavaDomacin() {
		if (tfDrzavaDomacin == null) {
			tfDrzavaDomacin = new JTextField();
			tfDrzavaDomacin.setText("*");
			tfDrzavaDomacin.addKeyListener(new KeyAdapter() {
				@Override
				public void keyPressed(KeyEvent arg0) {
					if (arg0.getKeyCode() == KeyEvent.VK_ENTER)
						btnPretraziti.doClick();
				}
			});
			tfDrzavaDomacin.setBounds(10, 37, 150, 20);
			tfDrzavaDomacin.setColumns(10);
		}
		return tfDrzavaDomacin;
	}
	
	private JLabel getLblGodina() {
		if (lblGodina == null) {
			lblGodina = new JLabel("Godina:");
			lblGodina.setBounds(170, 20, 50, 14);
		}
		return lblGodina;
	}

	private JTextField getTfGodina() {
		if (tfGodina == null) {
			tfGodina = new JTextField();
			tfGodina.setText("*");
			tfGodina.addKeyListener(new KeyAdapter() {
				@Override
				public void keyPressed(KeyEvent arg0) {
					if (arg0.getKeyCode() == KeyEvent.VK_ENTER)
						btnPretraziti.doClick();
				}
			});
			tfGodina.setBounds(170, 37, 50, 20);
			tfGodina.setColumns(10);
		}
		return tfGodina;
	}
	
	private JLabel getLblSezona() {
		if (lblSezona == null) {
			lblSezona = new JLabel("Sezona:");
			lblSezona.setBounds(230, 20, 49, 14);
		}
		return lblSezona;
	}
	
	private JComboBox<Sezona> getCbSezona() {
		if (cbSezona == null) {
			cbSezona = new JComboBox<>(Sezona.values());
			cbSezona.setBounds(230, 37, 49, 20);
			cbSezona.setSelectedIndex(-1);
		}
		return cbSezona;
	}
	
	private JLabel getLblTip() {
		if (lblTip == null) {
			lblTip = new JLabel("Tip:");
			lblTip.setBounds(290, 20, 170, 14);
		}
		return lblTip; 
	}
	
	private JComboBox<TipIgara> getCbTip() {
		if (cbTip == null) {
			cbTip= new JComboBox<>(TipIgara.values());
			cbTip.setBounds(290, 37, 170, 20);
			cbTip.setSelectedIndex(-1);
		}
		return cbTip;
	}

	private JButton getBtnPretraziti() {
		if (btnPretraziti == null) {
			btnPretraziti = new JButton("Pretražiti");
			btnPretraziti.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent arg0) {
					osveziTabelu();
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
					tfDrzavaDomacin.setText("*");
					tfGodina.setText("*");
					cbSezona.setSelectedIndex(-1);
					cbTip.setSelectedIndex(-1);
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
			table = new JTable(new OlimpijskeIgreTableModel(olimpijskeIgre));
			table.setFillsViewportHeight(true);
			table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			table.getColumnModel().getColumn(0).setPreferredWidth(50);
			table.getColumnModel().getColumn(1).setPreferredWidth(40);
			table.getColumnModel().getColumn(2).setPreferredWidth(80);
			table.getColumnModel().getColumn(3).setPreferredWidth(80);
			table.getColumnModel().getColumn(4).setPreferredWidth(80);
			table.getColumnModel().getColumn(5).setPreferredWidth(80);
			table.getColumnModel().getColumn(6).setPreferredWidth(80);
		}
		return table;
	}
	
}

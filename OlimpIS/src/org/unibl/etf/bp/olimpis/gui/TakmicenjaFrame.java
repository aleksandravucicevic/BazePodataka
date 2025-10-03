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

import org.unibl.etf.bp.olimpis.entity.Disciplina;
import org.unibl.etf.bp.olimpis.entity.OlimpijskeIgre;
import org.unibl.etf.bp.olimpis.entity.Takmicenje;
import org.unibl.etf.bp.olimpis.enums.Pol;
import org.unibl.etf.bp.olimpis.enums.TipOK;
import org.unibl.etf.bp.olimpis.enums.TipTakmicenja;
import org.unibl.etf.bp.olimpis.util.SessionContext;
import org.unibl.etf.bp.olimpis.util.Utilities;

import javax.swing.JButton;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JComboBox;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.WindowEvent;
import java.util.List;

@SuppressWarnings("serial")
public class TakmicenjaFrame extends JFrame {
	
	private TakmicenjaFrame ovaj;
	private List<Takmicenje> takmicenja;

	private Takmicenje odabranoTakmicenje;

	private JPanel contentPane;
	private JPanel panel;
	private JPanel panelPodaci;
	private JPanel panelOpcije;
	private JPanel panelPretraga;
	private JButton btnDodati;
	private JButton btnIzmeniti;
	private JButton btnObrisati;
	private JButton btnPrihvatiti;
	private JLabel lblOI;
	private JComboBox<OlimpijskeIgre> cbOI;
	private JLabel lblDisciplina;
	private JComboBox<Disciplina> cbDisciplina;
	private JLabel lblPol;
	private JComboBox<Pol> cbPol;
	private JLabel lblTip;
	private JComboBox<TipTakmicenja> cbTip;
	private JButton btnPretraziti;
	private JButton btnPrikazatiSve;
	private JScrollPane scrollPane;
	private JTable table;

	/**
	 * Create the frame.
	 */
	public TakmicenjaFrame(boolean odabirTakmicenja) {
		ovaj = this;
		takmicenja = Utilities.getDataAccessFactory().getTakmicenjeDataAccess().takmicenja(null, null, null, null, null);

		initialize();

		if (!odabirTakmicenja)
			btnPrihvatiti.setVisible(false);
	}

	public Takmicenje getOdabranoTakmicenje() {
		return odabranoTakmicenje;
	}

	private void osveziTabelu() {
		Integer idOlimpijskihIgara = null;
		Integer idSporta = null;
		String nazivDiscipline = null;
		Pol pol = null;
		TipTakmicenja tip = null;
			
		if (cbOI.getSelectedItem() != null)
			idOlimpijskihIgara = ((OlimpijskeIgre) cbOI.getSelectedItem()).getIdOlimpijskihIgara();
		if (cbDisciplina.getSelectedItem() != null) {
			idSporta = ((Disciplina) cbDisciplina.getSelectedItem()).getSport().getIdSporta();
			nazivDiscipline = ((Disciplina) cbDisciplina.getSelectedItem()).getNazivDiscipline();
		}
		if(cbPol.getSelectedItem() != null)
			pol = (Pol) cbPol.getSelectedItem();
		if(cbTip.getSelectedItem() != null)
			tip = (TipTakmicenja) cbTip.getSelectedItem();
		
		takmicenja = Utilities.getDataAccessFactory().getTakmicenjeDataAccess()
				.takmicenja(idOlimpijskihIgara, idSporta, nazivDiscipline, pol, tip);

		TakmicenjeTableModel ftm = (TakmicenjeTableModel) table.getModel();
		ftm.setPodaci(takmicenja);
		ftm.fireTableDataChanged();
	}

	private void initialize() {
		setTitle("Takmicenja");
		setBounds(100, 100, 915, 420);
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
			panelPretraga.add(getBtnPretraziti());
			panelPretraga.add(getBtnPrikazatiSve());
			panelPretraga.add(getCbOI());
			panelPretraga.add(getLblOI());
			panelPretraga.add(getCbDisciplina());
			panelPretraga.add(getLblDisciplina());
			panelPretraga.add(getCbPol());
			panelPretraga.add(getLblPol());
			panelPretraga.add(getCbTip());
			panelPretraga.add(getLblTip());
		}
		return panelPretraga;
	}

	private JButton getBtnDodati() {
		if (btnDodati == null) {
			btnDodati = new JButton("");
			btnDodati.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent arg0) {
					TakmicenjeDialog pd = new TakmicenjeDialog();
					pd.setVisible(true);
					if (pd.getDialogResult().equalsIgnoreCase("OK")) {
						osveziTabelu();
						JOptionPane.showMessageDialog(ovaj, "Novo takmicenje je uspešno dodano!", "Poruka", JOptionPane.INFORMATION_MESSAGE);
					}
				}
			});
			btnDodati.setIcon(new ImageIcon(TakmicenjaFrame.class.getResource(Utilities.IMAGE_RESOURCES_PATH + "Add_32.png")));
			btnDodati.setToolTipText("Dodati novi predmet");
			if(SessionContext.getInstance().getTipAktivnogKomiteta() != TipOK.MOK)
				btnDodati.setEnabled(false);
			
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
						JOptionPane.showMessageDialog(ovaj, "Takmicenje nije odabrano!", "Greška", JOptionPane.ERROR_MESSAGE);
					} else {
						Takmicenje odabranoTakmicenje = ((TakmicenjeTableModel) table.getModel()).getTakmicenjeAtRow(table.getSelectedRow());
						TakmicenjeDialog td = new TakmicenjeDialog(odabranoTakmicenje);
						td.setVisible(true);
						if (td.getDialogResult().equalsIgnoreCase("OK")) {
							osveziTabelu();
							JOptionPane.showMessageDialog(ovaj, "Takmičenje je uspešno ažurirano!", "Poruka", JOptionPane.INFORMATION_MESSAGE);
						}
					}
				}
			});
			btnIzmeniti.setIcon(new ImageIcon(TakmicenjaFrame.class.getResource(Utilities.IMAGE_RESOURCES_PATH + "Edit_32.png")));
			btnIzmeniti.setToolTipText("Izmeniti odabrano takmicenje");
			if(SessionContext.getInstance().getTipAktivnogKomiteta() != TipOK.MOK)
				btnIzmeniti.setEnabled(false);
			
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
						JOptionPane.showMessageDialog(ovaj, "Takmicenje nije odabrano!", "Greška", JOptionPane.ERROR_MESSAGE);
					} else {
						Takmicenje odabranoTakmicenje = ((TakmicenjeTableModel) table.getModel()).getTakmicenjeAtRow(table.getSelectedRow());
						int odabir = JOptionPane.showOptionDialog(ovaj, "Da li ste sigurni da želite obrisati odabrano takmičenje?", "Potvrda brisanja", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null, Utilities.YES_NO_OPTIONS, Utilities.YES_NO_OPTIONS[1]);
						if (odabir == JOptionPane.YES_OPTION) {
							if (Utilities.getDataAccessFactory().getTakmicenjeDataAccess().obrisiTakmicenje(odabranoTakmicenje.getIdTakmicenja())) {
								osveziTabelu();
								JOptionPane.showMessageDialog(ovaj, "Takmičenje je uspešno obrisano!", "Poruka", JOptionPane.INFORMATION_MESSAGE);
							} else
								JOptionPane.showMessageDialog(ovaj, "Takmičenje nije uspešno obrisano!", "Poruka", JOptionPane.INFORMATION_MESSAGE);
						}
					}
				}
			});
			btnObrisati.setIcon(new ImageIcon(TakmicenjaFrame.class.getResource(Utilities.IMAGE_RESOURCES_PATH + "Delete_32.png")));
			btnObrisati.setToolTipText("Obrisati odabrano takmičenje");
			if(SessionContext.getInstance().getTipAktivnogKomiteta() != TipOK.MOK)
				btnObrisati.setEnabled(false);
			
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
						JOptionPane.showMessageDialog(ovaj, "Takmičenje nije odabrano!", "Greška", JOptionPane.ERROR_MESSAGE);
					} else {
						odabranoTakmicenje = ((TakmicenjeTableModel) table.getModel()).getTakmicenjeAtRow(table.getSelectedRow());
						ovaj.getToolkit().getSystemEventQueue().postEvent(new WindowEvent(ovaj, WindowEvent.WINDOW_CLOSING));
					}
				}
			});
			btnPrihvatiti.setIcon(new ImageIcon(TakmicenjaFrame.class.getResource(Utilities.IMAGE_RESOURCES_PATH + "Check_32.png")));
			btnPrihvatiti.setToolTipText("Prihvatiti odabrano takmičenje");
			btnPrihvatiti.setBounds(204, 0, 58, 58);
		}
		return btnPrihvatiti;
	}
	
	private JLabel getLblOI() {
		if (lblOI == null) {
			lblOI = new JLabel("Olimpijske igre:");
			lblOI.setBounds(10, 20, 200, 14);
		}
		return lblOI;
	}

	private JComboBox<OlimpijskeIgre> getCbOI() {
		if (cbOI == null) {
			cbOI = new JComboBox<>(Utilities.getDataAccessFactory().getOlimpijskeIgreDataAccess().olimpijskeIgre("*", null, null, null).toArray(new OlimpijskeIgre[] {}));
			cbOI.setBounds(10, 37, 200, 20);
			cbOI.setSelectedIndex(-1);
		}
		return cbOI;
	}
	
	private JLabel getLblDisciplina() {
		if (lblDisciplina == null) {
			lblDisciplina = new JLabel("Discipline:");
			lblDisciplina.setBounds(220, 20, 200, 14);
		}
		return lblDisciplina;
	}

	private JComboBox<Disciplina> getCbDisciplina() {
		if (cbDisciplina == null) {
			cbDisciplina = new JComboBox<>(Utilities.getDataAccessFactory().getDisciplinaDataAccess().discipline(null).toArray(new Disciplina[] {}));
			cbDisciplina.setBounds(220, 37, 200, 20);
			cbDisciplina.setSelectedIndex(-1);
		}
		return cbDisciplina;
	}
	
	private JLabel getLblPol() {
		if (lblPol == null) {
			lblPol = new JLabel("Pol:");
			lblPol.setBounds(430, 20, 80, 14);
		}
		return lblPol;
	}

	private JComboBox<Pol> getCbPol() {
		if (cbPol == null) {
			cbPol = new JComboBox<>(Pol.values());
			cbPol.setBounds(430, 37, 80, 20);
			cbPol.setSelectedIndex(-1);
		}
		return cbPol;
	}

	private JLabel getLblTip() {
		if (lblTip == null) {
			lblTip = new JLabel("Tip:");
			lblTip.setBounds(520, 20, 90, 14);
		}
		return lblTip;
	}

	private JComboBox<TipTakmicenja> getCbTip() {
		if (cbTip == null) {
			cbTip = new JComboBox<>(TipTakmicenja.values());
			cbTip.setBounds(520, 37, 90, 20);
			cbTip.setSelectedIndex(-1);
		}
		return cbTip;
	}

	private JButton getBtnPretraziti() {
		if (btnPretraziti == null) {
			btnPretraziti = new JButton("Pretražiti");
			btnPretraziti.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					osveziTabelu();
				}
			});
			btnPretraziti.setBounds(670, 36, 100, 23);
		}
		return btnPretraziti;
	}

	private JButton getBtnPrikazatiSve() {
		if (btnPrikazatiSve == null) {
			btnPrikazatiSve = new JButton("Prikazati sve");
			btnPrikazatiSve.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					cbOI.setSelectedIndex(-1);
					cbDisciplina.setSelectedIndex(-1);
					cbPol.setSelectedIndex(-1);
					cbTip.setSelectedIndex(-1);
					osveziTabelu();
				}
			});
			btnPrikazatiSve.setBounds(770, 36, 100, 23);
		}
		return btnPrikazatiSve;
	}

	private JScrollPane getScrollPane() {
		if (scrollPane == null) {
			scrollPane = new JScrollPane();
			scrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
			scrollPane.setViewportView(getTable());
		}
		return scrollPane;
	}

	private JTable getTable() {
		if (table == null) {
			table = new JTable(new TakmicenjeTableModel(takmicenja));
			table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			table.setFillsViewportHeight(true);
			table.getColumnModel().getColumn(0).setPreferredWidth(50);
			table.getColumnModel().getColumn(1).setPreferredWidth(200);
			table.getColumnModel().getColumn(2).setPreferredWidth(150);
			table.getColumnModel().getColumn(3).setPreferredWidth(180);
			table.getColumnModel().getColumn(4).setPreferredWidth(40);
			table.getColumnModel().getColumn(4).setPreferredWidth(80);
		}
		return table;
	}
	
}

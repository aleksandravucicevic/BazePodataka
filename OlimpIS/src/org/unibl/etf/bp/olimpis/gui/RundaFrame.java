package org.unibl.etf.bp.olimpis.gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.WindowEvent;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.ScrollPaneConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;

import org.unibl.etf.bp.olimpis.entity.Runda;
import org.unibl.etf.bp.olimpis.entity.Takmicenje;
import org.unibl.etf.bp.olimpis.enums.Faza;
import org.unibl.etf.bp.olimpis.util.Utilities;

@SuppressWarnings("serial")
public class RundaFrame extends JFrame {

	private RundaFrame ovaj;
	private List<Runda> runde;

	private Runda odabranaRunda;

	private JPanel contentPane;
	private JPanel panel;
	private JPanel panelPodaci;
	private JPanel panelOpcije;
	private JPanel panelPretraga;
	private JButton btnDodati;
	private JButton btnIzmeniti;
	private JButton btnObrisati;
	private JButton btnPrihvatiti;
	private JLabel lblRedniBrojRunde;
	private JTextField tfRedniBrojRunde;
	private JLabel lblTakmicenje;
	private JComboBox<Takmicenje> cbTakmicenje;
	private JLabel lblFaza;
	private JComboBox<Faza> cbFaza;
	private JButton btnPretraziti;
	private JButton btnPrikazatiSve;
	private JScrollPane scrollPane;
	private JTable table;

	/**
	 * Create the frame.
	 */
	public RundaFrame(boolean odabirRunde) {
		ovaj = this;
		runde = Utilities.getDataAccessFactory().getRundaDataAccess().runde(null, null, null);

		initialize();

		if (!odabirRunde)
			btnPrihvatiti.setVisible(false);
	}

	public Runda getOdabranaRunda() {
		return odabranaRunda;
	}

	private void osveziTabelu() {
		Integer rb = null;
		String unos = tfRedniBrojRunde.getText().trim();
		
		if(!tfRedniBrojRunde.getText().isBlank()) {
			if (Utilities.tryParseInt(unos))
				rb = Integer.parseInt(tfRedniBrojRunde.getText());
			else {
				JOptionPane.showMessageDialog(ovaj,
						"Redni broj runde nije pravilno popunjen!",
						"Greška", JOptionPane.ERROR_MESSAGE);
				return;
			}
		}
		
		Integer idTakmicenja = null;
		Faza faza = null;
		
		if (cbTakmicenje.getSelectedItem() != null)
			idTakmicenja = ((Takmicenje) cbTakmicenje.getSelectedItem()).getIdTakmicenja();
		if (cbFaza.getSelectedItem() != null) {
			faza = ((Faza) cbFaza.getSelectedItem());
		}
		
		runde = Utilities.getDataAccessFactory().getRundaDataAccess()
				.runde(rb, idTakmicenja, faza);
		
		RundaTableModel ftm = (RundaTableModel) table.getModel();
		ftm.setPodaci(runde);
		ftm.fireTableDataChanged();
	}

	private void initialize() {
		setTitle("Runde");
		setBounds(100, 100, 875, 420);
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
			panelPretraga.add(getLblRedniBrojRunde());
			panelPretraga.add(getTfRedniBrojRunde());
			panelPretraga.add(getLblFaza());
			panelPretraga.add(getCbFaza());
			panelPretraga.add(getBtnPretraziti());
			panelPretraga.add(getBtnPrikazatiSve());
			panelPretraga.add(getCbTakmicenje());
			panelPretraga.add(getLblTakmicenje());
		}
		return panelPretraga;
	}

	private JButton getBtnDodati() {
		if (btnDodati == null) {
			btnDodati = new JButton("");
			btnDodati.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent arg0) {
					RundaDialog rd = new RundaDialog();
					rd.setVisible(true);
					if (rd.getDialogResult().equalsIgnoreCase("OK")) {
						osveziTabelu();
						JOptionPane.showMessageDialog(ovaj, "Nova runda je uspešno dodana!", "Poruka", JOptionPane.INFORMATION_MESSAGE);
					}
				}
			});
			btnDodati.setIcon(new ImageIcon(RundaFrame.class.getResource(Utilities.IMAGE_RESOURCES_PATH + "Add_32.png")));
			btnDodati.setToolTipText("Dodata nova runda");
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
						JOptionPane.showMessageDialog(ovaj, "Runda nije odabrana!", "Greška", JOptionPane.ERROR_MESSAGE);
					} else {
						Runda odabranaRunda = ((RundaTableModel) table.getModel()).getRundaAtRow(table.getSelectedRow());
						RundaDialog rd = new RundaDialog(odabranaRunda);
						rd.setVisible(true);
						if (rd.getDialogResult().equalsIgnoreCase("OK")) {
							osveziTabelu();
							JOptionPane.showMessageDialog(ovaj, "Runda je uspešno ažurirana!", "Poruka", JOptionPane.INFORMATION_MESSAGE);
						}
					}
				}
			});
			btnIzmeniti.setIcon(new ImageIcon(RundaFrame.class.getResource(Utilities.IMAGE_RESOURCES_PATH + "Edit_32.png")));
			btnIzmeniti.setToolTipText("Izmeniti odabranu rundu");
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
						JOptionPane.showMessageDialog(ovaj, "Runda nije odabrana!", "Greška", JOptionPane.ERROR_MESSAGE);
					} else {
						Runda odabranaRunda = ((RundaTableModel) table.getModel()).getRundaAtRow(table.getSelectedRow());
						int odabir = JOptionPane.showOptionDialog(ovaj, "Da li ste sigurni da želite obrisati odabrano takmičenje?", "Potvrda brisanja", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null, Utilities.YES_NO_OPTIONS, Utilities.YES_NO_OPTIONS[1]);
						if (odabir == JOptionPane.YES_OPTION) {
							if (Utilities.getDataAccessFactory().getRundaDataAccess().obrisiRundu(odabranaRunda.getRedniBroj(), odabranaRunda.getTakmicenje().getIdTakmicenja(), odabranaRunda.getFaza())) {
								osveziTabelu();
								JOptionPane.showMessageDialog(ovaj, "Runda je uspešno obrisana!", "Poruka", JOptionPane.INFORMATION_MESSAGE);
							} else
								JOptionPane.showMessageDialog(ovaj, "Runda nije uspešno obrisana!", "Poruka", JOptionPane.INFORMATION_MESSAGE);
						}
					}
				}
			});
			btnObrisati.setIcon(new ImageIcon(RundaFrame.class.getResource(Utilities.IMAGE_RESOURCES_PATH + "Delete_32.png")));
			btnObrisati.setToolTipText("Obrisati odabranu rundu");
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
						JOptionPane.showMessageDialog(ovaj, "Runda nije odabrana!", "Greška", JOptionPane.ERROR_MESSAGE);
					} else {
						odabranaRunda = ((RundaTableModel) table.getModel()).getRundaAtRow(table.getSelectedRow());
						ovaj.getToolkit().getSystemEventQueue().postEvent(new WindowEvent(ovaj, WindowEvent.WINDOW_CLOSING));
					}
				}
			});
			btnPrihvatiti.setIcon(new ImageIcon(RundaFrame.class.getResource(Utilities.IMAGE_RESOURCES_PATH + "Check_32.png")));
			btnPrihvatiti.setToolTipText("Prihvatiti odabranu rundu");
			btnPrihvatiti.setBounds(204, 0, 58, 58);
		}
		return btnPrihvatiti;
	}

	private JLabel getLblRedniBrojRunde() {
		if (lblRedniBrojRunde == null) {
			lblRedniBrojRunde = new JLabel("Runda:");
			lblRedniBrojRunde.setBounds(10, 20, 100, 14);
		}
		return lblRedniBrojRunde;
	}

	private JTextField getTfRedniBrojRunde() {
		if (tfRedniBrojRunde == null) {
			tfRedniBrojRunde = new JTextField();
			tfRedniBrojRunde.setText(null);
			tfRedniBrojRunde.addKeyListener(new KeyAdapter() {
				@Override
				public void keyPressed(KeyEvent arg0) {
					if (arg0.getKeyCode() == KeyEvent.VK_ENTER)
						btnPretraziti.doClick();
				}
			});
			tfRedniBrojRunde.setColumns(10);
			tfRedniBrojRunde.setBounds(10, 37, 80, 20);
		}
		return tfRedniBrojRunde;
	}
	
	private JLabel getLblTakmicenje() {
		if (lblTakmicenje == null) {
			lblTakmicenje = new JLabel("Takmicenje:");
			lblTakmicenje.setBounds(100, 20, 300, 14);
		}
		return lblTakmicenje;
	}

	private JComboBox<Takmicenje> getCbTakmicenje() {
		if (cbTakmicenje == null) {
			cbTakmicenje = new JComboBox<>(Utilities.getDataAccessFactory().getTakmicenjeDataAccess().takmicenja(null, null, "*", null, null).toArray(new Takmicenje[] {}));
			cbTakmicenje.setBounds(100, 37, 300, 20);
			cbTakmicenje.setSelectedIndex(-1);
		}
		return cbTakmicenje;
	}
	
	private JLabel getLblFaza() {
		if (lblFaza == null) {
			lblFaza = new JLabel("Faza:");
			lblFaza.setBounds(410, 20, 100, 14);
		}
		return lblFaza;
	}

	private JComboBox<Faza> getCbFaza() {
		if (cbFaza == null) {
			cbFaza = new JComboBox<>(Faza.values());
			cbFaza.setBounds(410, 37, 100, 20);
			cbFaza.setSelectedIndex(-1);
		}
		return cbFaza;
	}

	private JButton getBtnPretraziti() {
		if (btnPretraziti == null) {
			btnPretraziti = new JButton("Pretražiti");
			btnPretraziti.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					osveziTabelu();
				}
			});
			btnPretraziti.setBounds(538, 36, 100, 23);
		}
		return btnPretraziti;
	}

	private JButton getBtnPrikazatiSve() {
		if (btnPrikazatiSve == null) {
			btnPrikazatiSve = new JButton("Prikazati sve");
			btnPrikazatiSve.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					tfRedniBrojRunde.setText("");
					cbTakmicenje.setSelectedIndex(-1);
					cbFaza.setSelectedIndex(-1);
					osveziTabelu();
				}
			});
			btnPrikazatiSve.setBounds(648, 36, 100, 23);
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
			table = new JTable(new RundaTableModel(runde));
			table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			table.setFillsViewportHeight(true);
			table.getColumnModel().getColumn(0).setPreferredWidth(55);
			table.getColumnModel().getColumn(1).setPreferredWidth(170);
			table.getColumnModel().getColumn(2).setPreferredWidth(60);
			table.getColumnModel().getColumn(3).setPreferredWidth(50);
			table.getColumnModel().getColumn(4).setPreferredWidth(65);
			table.getColumnModel().getColumn(5).setPreferredWidth(60);
			table.getColumnModel().getColumn(6).setPreferredWidth(20);
		}
		return table;
	}
}

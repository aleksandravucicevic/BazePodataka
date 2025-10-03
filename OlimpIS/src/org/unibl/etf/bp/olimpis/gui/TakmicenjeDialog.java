package org.unibl.etf.bp.olimpis.gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import org.unibl.etf.bp.olimpis.entity.Disciplina;
import org.unibl.etf.bp.olimpis.entity.OlimpijskeIgre;
import org.unibl.etf.bp.olimpis.entity.Takmicenje;
import org.unibl.etf.bp.olimpis.enums.Pol;
import org.unibl.etf.bp.olimpis.enums.TipTakmicenja;
import org.unibl.etf.bp.olimpis.util.Utilities;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JComboBox;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.WindowEvent;

@SuppressWarnings("serial")
public class TakmicenjeDialog extends JDialog {
	
	private TakmicenjeDialog ovaj;
	private boolean izmena;
	private String dialogResult = "Cancel";

	private final JPanel contentPanel = new JPanel();
	private JTextField tfIdTakmicenja;
	private JComboBox<OlimpijskeIgre> cbOI;
	private JComboBox<Disciplina> cbDisciplina;
	private JComboBox<Pol> cbPol;
	private JComboBox<TipTakmicenja> cbTip;

	/**
	 * Create the dialog.
	 */
	public TakmicenjeDialog() {
		ovaj = this;
		izmena = false;

		initialize();
	}

	public TakmicenjeDialog(Takmicenje takmicenje) {
		ovaj = this;
		izmena = true;

		initialize();

		tfIdTakmicenja.setText(Integer.toString(takmicenje.getIdTakmicenja()));
		tfIdTakmicenja.setEditable(false);
		cbOI.setSelectedItem(takmicenje.getOlimpijskeIgre());
		cbDisciplina.setSelectedItem(takmicenje.getDisciplina());
		cbPol.setSelectedItem(takmicenje.getPol());
		cbTip.setSelectedItem(takmicenje.getTipTakmicenja());
	}

	public String getDialogResult() {
		return dialogResult;
	}

	private boolean proveriValidnostPolja() {
		if(izmena) {
			if (tfIdTakmicenja.getText().length() == 0) {
				JOptionPane.showMessageDialog(ovaj, "Identifikator takmičenja nije popunjen!", "Greška", JOptionPane.ERROR_MESSAGE);
			} else if (!(Utilities.tryParseInt(tfIdTakmicenja.getText()))
					|| Integer.valueOf(tfIdTakmicenja.getText()) < 1) {
				JOptionPane.showMessageDialog(ovaj, "Identifikator takmičenja nije pravilno popunjen!", "Greška",JOptionPane.ERROR_MESSAGE);
			}
		}
		
		if (cbOI.getSelectedIndex() == -1) {
			JOptionPane.showMessageDialog(ovaj,"Olimpijske igre nisu odabrane!", "Greška",JOptionPane.ERROR_MESSAGE);
		} else if (cbDisciplina.getSelectedIndex() == -1) {
			JOptionPane.showMessageDialog(ovaj, "Disciplina nije odabrana!", "Greška",JOptionPane.ERROR_MESSAGE);
		} else if (cbPol.getSelectedIndex() == -1) {
			JOptionPane.showMessageDialog(ovaj, "Pol nije odabran!", "Greška",JOptionPane.ERROR_MESSAGE);
		} else if (cbTip.getSelectedIndex() == -1) {
			JOptionPane.showMessageDialog(ovaj, "Tip takmičenja nije odabran!", "Greška",JOptionPane.ERROR_MESSAGE);
		} else
			return true;
		return false;
	}

	
	private void initialize() {
		setResizable(false);
		setModalityType(ModalityType.APPLICATION_MODAL);
		setTitle("Takmicenje");
		setBounds(100, 100, 355, 280);
		setLocationRelativeTo(null);
		getContentPane().setLayout(new BorderLayout());
		this.contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(this.contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JLabel lblIdentifikator = new JLabel("Identifikator takmičenja:");
			lblIdentifikator.setBounds(10, 11, 327, 14);
			contentPanel.add(lblIdentifikator);
		}
		{
			this.tfIdTakmicenja = new JTextField();
			this.tfIdTakmicenja.setColumns(10);
			this.tfIdTakmicenja.setBounds(10, 25, 327, 20);
			this.tfIdTakmicenja.setEditable(false);
			contentPanel.add(this.tfIdTakmicenja);
		}
		{
			JLabel lblOI = new JLabel("Olimpijske igre:");
			lblOI.setBounds(10, 51, 327, 14);
			contentPanel.add(lblOI);
		}
		{
			this.cbOI = new JComboBox<>(Utilities.getDataAccessFactory().getOlimpijskeIgreDataAccess().olimpijskeIgre("*", null, null, null).toArray(new OlimpijskeIgre[] {}));
			this.cbOI.setBounds(10, 65, 327, 20);
			contentPanel.add(this.cbOI);
		}
		{
			JLabel lblDisciplina = new JLabel("Disciplina:");
			lblDisciplina.setBounds(10, 91, 327, 14);
			contentPanel.add(lblDisciplina);
		}
		{
			this.cbDisciplina = new JComboBox<>(Utilities.getDataAccessFactory().getDisciplinaDataAccess().discipline(null).toArray(new Disciplina[] {}));
			this.cbDisciplina.setBounds(10, 105, 327, 20);
			contentPanel.add(this.cbDisciplina);
		}
		{
			JLabel lblPol = new JLabel("Pol:");
			lblPol.setBounds(10, 131, 327, 14);
			contentPanel.add(lblPol);
		}
		{
			Pol[] selektovaneVrijednosti = { Pol.musko, Pol.zensko };
			this.cbPol = new JComboBox<>(selektovaneVrijednosti);
			//this.cbPol = new JComboBox<>(Pol.values());
			this.cbPol.setBounds(10, 145, 327, 20);
			contentPanel.add(this.cbPol);
		}
		{
			JLabel lblTip = new JLabel("Tip takmičenja:");
			lblTip.setBounds(10, 171, 327, 14);
			contentPanel.add(lblTip);
		}
		{
			this.cbTip = new JComboBox<>(TipTakmicenja.values());
			this.cbTip.setBounds(10, 185, 327, 20);
			cbTip.setEnabled(false);
			contentPanel.add(this.cbTip);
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
							Integer id = izmena ? Integer.parseInt(tfIdTakmicenja.getText()) : null;
							Takmicenje takmicenje = new Takmicenje(id, (OlimpijskeIgre) cbOI.getSelectedItem(), (Disciplina) cbDisciplina.getSelectedItem(), (Pol) cbPol.getSelectedItem(), (TipTakmicenja) cbTip.getSelectedItem());
							boolean rezultat;
							if (izmena) {
								rezultat = Utilities.getDataAccessFactory().getTakmicenjeDataAccess().azurirajTakmicenje(takmicenje);
								if (!rezultat)
									JOptionPane.showMessageDialog(ovaj, "Takmicenje nije uspešno ažurirano!", "Poruka", JOptionPane.INFORMATION_MESSAGE);
							} else {
								rezultat = Utilities.getDataAccessFactory().getTakmicenjeDataAccess().dodajTakmicenje(takmicenje);
								if (!rezultat)
									JOptionPane.showMessageDialog(ovaj, "Takmičenje nije uspešno dodano!", "Poruka", JOptionPane.INFORMATION_MESSAGE);
							}
							if (rezultat) {
								dialogResult = e.getActionCommand();
								ovaj.getToolkit().getSystemEventQueue().postEvent(new WindowEvent(ovaj,WindowEvent.WINDOW_CLOSING));
							}

						}
					}
				});
				okButton.setIcon(new ImageIcon(TakmicenjeDialog.class.getResource(Utilities.IMAGE_RESOURCES_PATH + "Check_14.png")));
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
				cancelButton.setIcon(new ImageIcon(TakmicenjeDialog.class.getResource(Utilities.IMAGE_RESOURCES_PATH + "Cancel_14.png")));
				cancelButton.setActionCommand("Cancel");
				buttonPane.add(cancelButton);
			}
		}
	}
	
}

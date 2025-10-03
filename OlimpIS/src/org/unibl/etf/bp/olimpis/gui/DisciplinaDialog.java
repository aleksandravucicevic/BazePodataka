package org.unibl.etf.bp.olimpis.gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import org.unibl.etf.bp.olimpis.entity.Disciplina;
import org.unibl.etf.bp.olimpis.entity.Sport;
import org.unibl.etf.bp.olimpis.util.Utilities;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.WindowEvent;

@SuppressWarnings("serial")
public class DisciplinaDialog extends JDialog {
	
	private DisciplinaDialog ovaj;
	private boolean izmena;
	private String dialogResult = "Cancel";

	private final JPanel contentPanel = new JPanel();
	private JComboBox<Sport> cbSport;
	private JTextField tfNazivDiscipline;
	private String stariNazivDiscipline;

	/**
	 * Create the dialog.
	 */
	public DisciplinaDialog() {
		ovaj = this;
		izmena = false;

		initialize();
		
		cbSport.setSelectedItem(-1);
	}

	public DisciplinaDialog(Disciplina disciplina) {
		ovaj = this;
		izmena = true;

		initialize();
		
		cbSport.setSelectedItem(disciplina.getSport());
		cbSport.setEnabled(false);
		tfNazivDiscipline.setText(disciplina.getNazivDiscipline());
		
		stariNazivDiscipline = disciplina.getNazivDiscipline();
	}

	public String getDialogResult() {
		return dialogResult;
	}

	private boolean proveriValidnostPolja() {
		if(cbSport.getSelectedItem() == null) {
			JOptionPane.showMessageDialog(ovaj, "Sport nije izabran!", "Greška", JOptionPane.ERROR_MESSAGE);
		} else if (tfNazivDiscipline.getText().length() == 0) {
			JOptionPane.showMessageDialog(ovaj, "Naziv discipline nije popunjen!", "Greška", JOptionPane.ERROR_MESSAGE);
		} else if (!(Utilities.isTextValid(tfNazivDiscipline.getText()))) {
			JOptionPane.showMessageDialog(ovaj, "Naziv discipline nije pravilno popunjen!", "Greška", JOptionPane.ERROR_MESSAGE);
		} else
			return true;
		return false;
	}

	
	private void initialize() {
		setResizable(false);
		setModalityType(ModalityType.APPLICATION_MODAL);
		setTitle("Disciplina");
		setBounds(100, 100, 360, 175);
		setLocationRelativeTo(null);
		getContentPane().setLayout(new BorderLayout());
		this.contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(this.contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JLabel lblSport = new JLabel("Sport:");
			lblSport.setBounds(10, 11, 327, 14);
			contentPanel.add(lblSport);
		}
		{
			this.cbSport = new JComboBox<>(Utilities.getDataAccessFactory().getSportDataAccess().sportovi("*").toArray(new Sport[0]));
			this.cbSport.setBounds(10, 25, 327, 20);
			//this.cbSport.setEditable(false);
			contentPanel.add(this.cbSport);
		}
		{
			JLabel lblNazivDiscipline = new JLabel("Naziv discipline:");
			lblNazivDiscipline.setBounds(10, 51, 327, 14);
			contentPanel.add(lblNazivDiscipline);
		}
		{
			this.tfNazivDiscipline = new JTextField();
			this.tfNazivDiscipline.setColumns(10);
			this.tfNazivDiscipline.setBounds(10, 65, 327, 20);
			contentPanel.add(this.tfNazivDiscipline);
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
							Sport izabraniSport = (Sport) cbSport.getSelectedItem();
							Disciplina novaDisciplina = new Disciplina(izabraniSport ,tfNazivDiscipline.getText());
							boolean rezultat;
							if (izmena) {
								rezultat = Utilities.getDataAccessFactory()
										.getDisciplinaDataAccess()
										.azurirajDisciplinu(novaDisciplina, stariNazivDiscipline);
								if (!rezultat)
									JOptionPane.showMessageDialog(ovaj,
											"Disciplina nije uspešno ažurirana!",
											"Poruka",
											JOptionPane.INFORMATION_MESSAGE);
							} else {
								rezultat = Utilities.getDataAccessFactory()
										.getDisciplinaDataAccess().dodajDisciplinu(novaDisciplina);
								if (!rezultat)
									JOptionPane.showMessageDialog(ovaj,
											"Disciplina nije uspešno dodana!", "Poruka", JOptionPane.INFORMATION_MESSAGE);
							}
							if (rezultat) {
								dialogResult = e.getActionCommand();
								ovaj.getToolkit().getSystemEventQueue().postEvent(new WindowEvent(ovaj, WindowEvent.WINDOW_CLOSING));
							}

						}
					}
				});
				okButton.setIcon(new ImageIcon(DisciplinaDialog.class.getResource(Utilities.IMAGE_RESOURCES_PATH + "Check_14.png")));
				okButton.setActionCommand("OK");
				buttonPane.add(okButton);
				getRootPane().setDefaultButton(okButton);
			}
			{
				JButton cancelButton = new JButton("Otkazati");
				cancelButton.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						dialogResult = e.getActionCommand();
						ovaj.getToolkit().getSystemEventQueue().postEvent(new WindowEvent(ovaj, WindowEvent.WINDOW_CLOSING));
					}
				});
				cancelButton.setIcon(new ImageIcon(DisciplinaDialog.class.getResource(Utilities.IMAGE_RESOURCES_PATH + "Cancel_14.png")));
				cancelButton.setActionCommand("Cancel");
				buttonPane.add(cancelButton);
			}
		}
	}
	
}

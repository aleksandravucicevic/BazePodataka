package org.unibl.etf.bp.olimpis.gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import org.unibl.etf.bp.olimpis.entity.Runda;
import org.unibl.etf.bp.olimpis.entity.Takmicenje;
import org.unibl.etf.bp.olimpis.enums.Faza;
import org.unibl.etf.bp.olimpis.util.Utilities;

@SuppressWarnings("serial")
public class RundaDialog extends JDialog {
	
	private RundaDialog ovaj;
	private boolean izmena;
	private String dialogResult = "Cancel";
	
	private Runda staraRunda;

	private final JPanel contentPanel = new JPanel();
	private JTextField tfRedniBrojRunde;
	private JComboBox<Takmicenje> cbTakmicenje;
	private JComboBox<Faza> cbFaza;

	/**
	 * Create the dialog.
	 */
	public RundaDialog() {
		ovaj = this;
		izmena = false;

		initialize();
	}

	public RundaDialog(Runda runda) {
		ovaj = this;
		izmena = true;

		this.staraRunda = new Runda(runda.getRedniBroj(), runda.getTakmicenje(), runda.getFaza());
		
		initialize();

		tfRedniBrojRunde.setText(Integer.toString(runda.getRedniBroj()));
		cbTakmicenje.setSelectedItem(runda.getTakmicenje());
		cbTakmicenje.setEnabled(false);
		cbFaza.setSelectedItem(runda.getFaza());
	}

	public String getDialogResult() {
		return dialogResult;
	}

	private boolean proveriValidnostPolja() {
		if (tfRedniBrojRunde.getText().length() == 0) {
			JOptionPane.showMessageDialog(ovaj, "Redni broj runde nije popunjen!", "Greška", JOptionPane.ERROR_MESSAGE);
		} else if (!(Utilities.tryParseInt(tfRedniBrojRunde.getText()))
				|| Integer.valueOf(tfRedniBrojRunde.getText()) < 1) {
			JOptionPane.showMessageDialog(ovaj, "Redni broj runde nije pravilno popunjen!", "Greška",JOptionPane.ERROR_MESSAGE);
		} else if (cbTakmicenje.getSelectedIndex() == -1) {
			JOptionPane.showMessageDialog(ovaj,"Takmicenje nije odabrano!", "Greška",JOptionPane.ERROR_MESSAGE);
		} else if (cbFaza.getSelectedIndex() == -1) {
			JOptionPane.showMessageDialog(ovaj, "Faza nije odabrana!", "Greška",JOptionPane.ERROR_MESSAGE);
		} else
			return true;
		return false;
	}

	
	private void initialize() {
		setResizable(false);
		setModalityType(ModalityType.APPLICATION_MODAL);
		setTitle("Runda");
		setBounds(100, 100, 355, 200);
		setLocationRelativeTo(null);
		getContentPane().setLayout(new BorderLayout());
		this.contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(this.contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JLabel lblRedniBrojRunde = new JLabel("Redni broj runde:");
			lblRedniBrojRunde.setBounds(10, 11, 327, 14);
			contentPanel.add(lblRedniBrojRunde);
		}
		{
			this.tfRedniBrojRunde = new JTextField();
			this.tfRedniBrojRunde.setColumns(10);
			this.tfRedniBrojRunde.setBounds(10, 25, 327, 20);
			contentPanel.add(this.tfRedniBrojRunde);
		}
		{
			JLabel lblTakmicenje = new JLabel("Takmicenje:");
			lblTakmicenje.setBounds(10, 51, 327, 14);
			contentPanel.add(lblTakmicenje);
		}
		{
			this.cbTakmicenje = new JComboBox<>(Utilities.getDataAccessFactory().getTakmicenjeDataAccess().takmicenja(null, null, "*", null, null).toArray(new Takmicenje[] {}));
			this.cbTakmicenje.setBounds(10, 65, 327, 20);
			contentPanel.add(this.cbTakmicenje);
		}
		{
			JLabel lblFaza = new JLabel("Faza:");
			lblFaza.setBounds(10, 91, 327, 14);
			contentPanel.add(lblFaza);
		}
		{
			this.cbFaza = new JComboBox<>(Faza.values());
			this.cbFaza.setBounds(10, 105, 327, 20);
			contentPanel.add(this.cbFaza);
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
							Runda runda = new Runda(Integer.valueOf(tfRedniBrojRunde.getText()), (Takmicenje) cbTakmicenje.getSelectedItem(), (Faza) cbFaza.getSelectedItem());
							boolean rezultat;
							if (izmena) {
								rezultat = Utilities.getDataAccessFactory().getRundaDataAccess().azurirajRunda(staraRunda, runda);
								if (!rezultat)
									JOptionPane.showMessageDialog(ovaj, "Runda nije uspešno ažurirana!", "Poruka", JOptionPane.INFORMATION_MESSAGE);
							} else {
								rezultat = Utilities.getDataAccessFactory().getRundaDataAccess().dodajRunda(runda);
								if (!rezultat)
									JOptionPane.showMessageDialog(ovaj, "Runda nije uspešno dodana!", "Poruka", JOptionPane.INFORMATION_MESSAGE);
							}
							if (rezultat) {
								dialogResult = e.getActionCommand();
								ovaj.getToolkit().getSystemEventQueue().postEvent(new WindowEvent(ovaj,WindowEvent.WINDOW_CLOSING));
							}

						}
					}
				});
				okButton.setIcon(new ImageIcon(RundaDialog.class.getResource(Utilities.IMAGE_RESOURCES_PATH + "Check_14.png")));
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
				cancelButton.setIcon(new ImageIcon(RundaDialog.class.getResource(Utilities.IMAGE_RESOURCES_PATH + "Cancel_14.png")));
				cancelButton.setActionCommand("Cancel");
				buttonPane.add(cancelButton);
			}
		}
	}
}

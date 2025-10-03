package org.unibl.etf.bp.olimpis.gui;

import java.sql.Date;
import java.text.ParseException;
import java.util.Calendar;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.border.EmptyBorder;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.SpinnerDateModel;
import javax.swing.SpinnerNumberModel;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.WindowEvent;

import org.unibl.etf.bp.olimpis.entity.OlimpijskeIgre;
import org.unibl.etf.bp.olimpis.enums.Sezona;
import org.unibl.etf.bp.olimpis.enums.TipIgara;
import org.unibl.etf.bp.olimpis.util.Utilities;

@SuppressWarnings("serial")
public class OlimpijskeIgreDialog extends JDialog {
	
	private OlimpijskeIgreDialog ovaj;
	private boolean izmena;
	private String dialogResult = "Cancel";

	private final JPanel contentPanel = new JPanel();
	private JTextField tfIdOlimpijskihIgara;
	private JSpinner spGodina;
	private JComboBox<Sezona> cbSezona;
	private JComboBox<TipIgara> cbTip;
	private JTextField tfDrzavaDomacin;
	private JSpinner spOtvaranje;
	private JSpinner spZatvaranje;

	/**
	 * Create the dialog.
	 */
	public OlimpijskeIgreDialog() {
		ovaj = this;
		izmena = false;

		initialize();
	}

	public OlimpijskeIgreDialog(OlimpijskeIgre olimpijskeIgre) {
		ovaj = this;
		izmena = true;

		initialize();

		tfIdOlimpijskihIgara.setText(olimpijskeIgre.getIdOlimpijskihIgara().toString());
		tfIdOlimpijskihIgara.setEditable(false);
		spGodina.setValue(olimpijskeIgre.getGodina());
		cbSezona.setSelectedItem(olimpijskeIgre.getSezona());
		cbTip.setSelectedItem(olimpijskeIgre.getTip());
		tfDrzavaDomacin.setText(olimpijskeIgre.getDrzavaDomacin());
		spOtvaranje.setValue(new java.util.Date(olimpijskeIgre.getOtvaranje().getTime()));
		spZatvaranje.setValue(new java.util.Date(olimpijskeIgre.getZatvaranje().getTime()));
	}

	public String getDialogResult() {
		return dialogResult;
	}

	private boolean proveriValidnostPolja() {
		if(izmena) {
			if (tfIdOlimpijskihIgara.getText().length() == 0) {
				JOptionPane.showMessageDialog(ovaj,"Identifikator Olimpijskih igara nije popunjen!", "Greška",JOptionPane.ERROR_MESSAGE);
			} else if (!(Utilities.tryParseInt(tfIdOlimpijskihIgara.getText()))) {
				JOptionPane.showMessageDialog(ovaj,"Identifikator Olimpijskih igara nije pravilno popunjen!", "Greška",JOptionPane.ERROR_MESSAGE);
			}
		}
		
		Object value = spGodina.getValue();
		String godinaStr = (value != null) ?  value.toString().trim() : "";
		if (godinaStr.length() == 0) {
			JOptionPane.showMessageDialog(ovaj, "Godina nije popunjena!","Greška", JOptionPane.ERROR_MESSAGE);
		} else if (!(Utilities.isYearValid(godinaStr))) {
			JOptionPane.showMessageDialog(ovaj,"Godina nije pravilno popunjena!", "Greška",JOptionPane.ERROR_MESSAGE);
		} else if (cbSezona.getSelectedIndex() == -1) {
			JOptionPane.showMessageDialog(ovaj,"Sezona nije odabrana!", "Greška", JOptionPane.ERROR_MESSAGE);
		} else if (cbTip.getSelectedIndex() == -1) {
			JOptionPane.showMessageDialog(ovaj,"Tip igara nije odabran!", "Greška", JOptionPane.ERROR_MESSAGE);
		} else if (tfDrzavaDomacin.getText().length() == 0) {
			JOptionPane.showMessageDialog(ovaj, "Država domaćin nije popunjena!", "Greška", JOptionPane.ERROR_MESSAGE);
		} else if (!(Utilities.isTextValid(tfDrzavaDomacin.getText()))) {
			JOptionPane.showMessageDialog(ovaj,"Država domaćin nije pravilno popunjena!", "Greška",JOptionPane.ERROR_MESSAGE);
		} else if (spOtvaranje.getValue() == null) {
			JOptionPane.showMessageDialog(ovaj, "Datum otvaranja nije popunjen!","Greška", JOptionPane.ERROR_MESSAGE);
		} else if (spZatvaranje.getValue() == null) {
			JOptionPane.showMessageDialog(ovaj, "Datum zatvaranja nije popunjen!","Greška", JOptionPane.ERROR_MESSAGE);
		} else
			return true;
		return false;
	}

	private void initialize() {
		setResizable(false);
		setModalityType(ModalityType.APPLICATION_MODAL);
		setTitle("Olimpijske igre");
		setBounds(100, 100, 360, 375);
		setLocationRelativeTo(null);
		getContentPane().setLayout(new BorderLayout());
		this.contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(this.contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JLabel lblIdOlimpijskihIgara = new JLabel("Identifikator Olimpijskih igara:");
			lblIdOlimpijskihIgara.setBounds(10, 11, 327, 14);
			contentPanel.add(lblIdOlimpijskihIgara);
		}
		{
			this.tfIdOlimpijskihIgara = new JTextField();
			this.tfIdOlimpijskihIgara.setBounds(10, 25, 327, 20);
			this.tfIdOlimpijskihIgara.setColumns(10);
			this.tfIdOlimpijskihIgara.setEditable(false);
			contentPanel.add(this.tfIdOlimpijskihIgara);
		}
		{
			JLabel lblGodina = new JLabel("Godina:");
			lblGodina.setBounds(10, 51, 327, 14);
			contentPanel.add(lblGodina);
		}
		{
			SpinnerNumberModel model = new SpinnerNumberModel(2025, 1896, 2100, 1);
			this.spGodina = new JSpinner(model);
			this.spGodina.setBounds(10, 65, 327, 20);
			JSpinner.NumberEditor editor = new JSpinner.NumberEditor(spGodina, "#");
			editor.getTextField().setHorizontalAlignment(JTextField.LEFT);
			spGodina.setEditor(editor);
			contentPanel.add(this.spGodina);
		}
		{
			JLabel lblSezona = new JLabel("Sezona:");
			lblSezona.setBounds(10, 91, 327, 14);
			contentPanel.add(lblSezona);
		}
		{
			this.cbSezona = new JComboBox<>(Sezona.values());
			this.cbSezona.setBounds(10, 105, 327, 20);
			contentPanel.add(this.cbSezona);
		}
		{
			JLabel lblTip = new JLabel("Tip:");
			lblTip.setBounds(10, 131, 327, 14);
			contentPanel.add(lblTip);
		}
		{
			this.cbTip = new JComboBox<>(TipIgara.values());
			this.cbTip.setBounds(10, 145, 327, 20);
			contentPanel.add(this.cbTip);
		}
		{
			JLabel lblDrzavaDomacin = new JLabel("Domaćin:");
			lblDrzavaDomacin.setBounds(10, 171, 327, 14);
			contentPanel.add(lblDrzavaDomacin);
		}
		{
			this.tfDrzavaDomacin = new JTextField();
			this.tfDrzavaDomacin.setBounds(10, 185, 327, 20);
			this.tfDrzavaDomacin.setColumns(10);
			contentPanel.add(this.tfDrzavaDomacin);
		}
		{
			JLabel lblOtvaranje = new JLabel("Otvaranje:");
			lblOtvaranje.setBounds(10, 211, 327, 14);
			contentPanel.add(lblOtvaranje);
		}
		{
			SpinnerDateModel modelOtvaranje = new SpinnerDateModel(new Date(System.currentTimeMillis()), null, null, Calendar.DAY_OF_MONTH);
			this.spOtvaranje = new JSpinner(modelOtvaranje);
			
			JSpinner.DateEditor editorOtvaranje = new JSpinner.DateEditor(spOtvaranje, "yyyy-MM-dd");
			editorOtvaranje.getTextField().setHorizontalAlignment(JTextField.LEFT);
			spOtvaranje.setEditor(editorOtvaranje);
			this.spOtvaranje.setBounds(10, 225, 327, 20);
			spOtvaranje.setPreferredSize(new Dimension(120, 25));
			contentPanel.add(this.spOtvaranje);
		}
		{
			JLabel lblZatvaranje = new JLabel("Zatvaranje:");
			lblZatvaranje.setBounds(10, 251, 241, 14);
			contentPanel.add(lblZatvaranje);
		}
		{
			SpinnerDateModel modelZatvaranje = new SpinnerDateModel(new Date(System.currentTimeMillis()), null, null, Calendar.DAY_OF_MONTH);
			this.spZatvaranje = new JSpinner(modelZatvaranje);
			
			JSpinner.DateEditor editorZatvaranje = new JSpinner.DateEditor(spZatvaranje, "yyyy-MM-dd");
			editorZatvaranje.getTextField().setHorizontalAlignment(JTextField.LEFT);
			spZatvaranje.setEditor(editorZatvaranje);
			this.spZatvaranje.setBounds(10, 265, 327, 20);
			spZatvaranje.setPreferredSize(new Dimension(120, 25));
			contentPanel.add(this.spZatvaranje);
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
							try {
								spOtvaranje.commitEdit();
								spZatvaranje.commitEdit();
							} catch(ParseException ex) {
								JOptionPane.showMessageDialog(ovaj,"Datum nije pravilno unesen!","Greška",JOptionPane.ERROR_MESSAGE);
								return;
							}
							Integer id = izmena ? Integer.parseInt(tfIdOlimpijskihIgara.getText()) : null;
							Integer godina = (Integer) spGodina.getValue();
							Date otvaranje = Utilities.getSqlDateFromSpinner(spOtvaranje);
							Date zatvaranje = Utilities.getSqlDateFromSpinner(spZatvaranje);
							OlimpijskeIgre oi = new OlimpijskeIgre(id, godina, (Sezona) cbSezona.getSelectedItem(), (TipIgara) cbTip.getSelectedItem(), tfDrzavaDomacin.getText(), otvaranje, zatvaranje);			
							boolean rezultat;
							if (izmena) {
								rezultat = Utilities.getDataAccessFactory().getOlimpijskeIgreDataAccess().azurirajOlimpijskeIgre(oi);
								if (!rezultat)
									JOptionPane.showMessageDialog(ovaj,"Olimpijske igre nisu uspešno ažurirane!","Poruka",JOptionPane.INFORMATION_MESSAGE);
							} else {
								rezultat = Utilities.getDataAccessFactory().getOlimpijskeIgreDataAccess().dodajOlimpijskeIgre(oi);
								if (!rezultat)
									JOptionPane.showMessageDialog(ovaj,"Olimpijske igre nisu uspešno dodane!","Poruka",JOptionPane.INFORMATION_MESSAGE);
							}
							if (rezultat) {
								dialogResult = e.getActionCommand();
								ovaj.getToolkit().getSystemEventQueue().postEvent(new WindowEvent(ovaj,WindowEvent.WINDOW_CLOSING));
							}

						}
					}
				});
				okButton.setIcon(new ImageIcon(OlimpijskeIgre.class.getResource(Utilities.IMAGE_RESOURCES_PATH + "Check_14.png")));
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
				cancelButton.setIcon(new ImageIcon(OlimpijskeIgreDialog.class.getResource(Utilities.IMAGE_RESOURCES_PATH + "Cancel_14.png")));
				cancelButton.setActionCommand("Cancel");
				buttonPane.add(cancelButton);
			}
		}
	}
	
}

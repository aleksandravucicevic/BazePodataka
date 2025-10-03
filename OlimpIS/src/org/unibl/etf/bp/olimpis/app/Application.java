package org.unibl.etf.bp.olimpis.app;

import java.awt.EventQueue;
import java.util.List;
import javax.swing.UIManager;
import org.unibl.etf.bp.olimpis.entity.OlimpijskiKomitet;
import org.unibl.etf.bp.olimpis.gui.GlavniProzor;
import org.unibl.etf.bp.olimpis.gui.KomitetLoginDialog;
import org.unibl.etf.bp.olimpis.util.Utilities;

public class Application {

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			UIManager.setLookAndFeel("com.sun.java.swing.plaf.windows.WindowsLookAndFeel");
		} catch (Throwable e) {
			e.printStackTrace();
		}
		
		List<OlimpijskiKomitet> komiteti = Utilities.getDataAccessFactory().getOlimpijskiKomitetDataAccess().olimpijskiKomiteti();
		KomitetLoginDialog loginDialog = new KomitetLoginDialog(null, komiteti);
		loginDialog.setVisible(true);
		
		if(!loginDialog.isConfirmed())
			System.exit(0);
		
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					GlavniProzor frame = new GlavniProzor();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	
}

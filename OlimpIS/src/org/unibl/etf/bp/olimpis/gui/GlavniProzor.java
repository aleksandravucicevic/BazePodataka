package org.unibl.etf.bp.olimpis.gui;

import java.awt.BorderLayout;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import org.unibl.etf.bp.olimpis.enums.TipOK;
import org.unibl.etf.bp.olimpis.util.SessionContext;
import org.unibl.etf.bp.olimpis.util.Utilities;

import java.awt.Frame;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.KeyStroke;

import java.awt.event.KeyEvent;
import java.awt.event.InputEvent;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

@SuppressWarnings("serial")
public class GlavniProzor extends JFrame {
	
	private JFrame ovaj;

	private JPanel contentPane;
	private JMenuBar menuBar;
	private JMenu mnAplikacija;
	private JMenuItem mntmIzlaz;
	private JMenu mnSifarnici;
	private JMenuItem mntmOlimpijskeIgre;
	private JMenuItem mntmSportovi;
	private JMenuItem mntmDiscipline;
	private JMenuItem mntmSportisti;
	private JMenuItem mntmTakmicenja;
	private JMenuItem mntmRunde;
	private JMenu mnPrijava;
	private JMenuItem mntmPrijava;
	private JMenu mnTakmicarskiNastup;
	private JMenuItem mntmTakmicarskiNastup;
	private JMenu mnIzvestaji;
	private JMenuItem mntmZavrseniNastupi;

	/**
	 * Create the frame.
	 */
	public GlavniProzor() {
		initialize();
	}

	private void initialize() {
		ovaj = this;
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent arg0) {
				int rezultat = JOptionPane.showOptionDialog(ovaj,
						"Da li ste sigurni da želite zatvoriti aplikaciju?",
						"Potvrda zatvaranja", JOptionPane.YES_NO_OPTION,
						JOptionPane.QUESTION_MESSAGE, null,
						Utilities.YES_NO_OPTIONS,
						Utilities.YES_NO_OPTIONS[1]);
				if (rezultat == JOptionPane.YES_OPTION)
					System.exit(0);
			}
		});
		setTitle("OlimpIS - Olimpijski informacioni sistem");
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		setBounds(100, 100, 815, 420);
		setLocationRelativeTo(null);
		setExtendedState(Frame.MAXIMIZED_BOTH);
		setJMenuBar(getMenuBar_1());
		
		prilagodiMeniPoTipuKomiteta();
		
		BackgroundPanel backgroundPanel = new BackgroundPanel(Utilities.IMAGE_RESOURCES_PATH + "olympic_logo.png");
		backgroundPanel.setLayout(new BorderLayout());
		
		this.contentPane = new JPanel();
		this.contentPane.setOpaque(false);
		this.contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		this.contentPane.setLayout(new BorderLayout(0, 0));
		
		backgroundPanel.add(this.contentPane, BorderLayout.CENTER);
		super.setContentPane(backgroundPanel);
	}

	private JMenuBar getMenuBar_1() {
		if (menuBar == null) {
			menuBar = new JMenuBar();
			menuBar.add(getMnAplikacija());
			menuBar.add(getMnSifarnici());
			menuBar.add(getMnPrijava());
			menuBar.add(getMnTakmicarskiNastup());
			menuBar.add(getMnIzvestaji());
		}
		return menuBar;
	}

	private JMenu getMnAplikacija() {
		if (mnAplikacija == null) {
			mnAplikacija = new JMenu("Aplikacija");
			mnAplikacija.setMnemonic('A');
			mnAplikacija.add(getMntmIzlaz());
		}
		return mnAplikacija;
	}

	@SuppressWarnings("deprecation")
	private JMenuItem getMntmIzlaz() {
		if (mntmIzlaz == null) {
			mntmIzlaz = new JMenuItem("Izlaz");
			mntmIzlaz.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent arg0) {
					ovaj.getToolkit().getSystemEventQueue().postEvent(new WindowEvent(ovaj, WindowEvent.WINDOW_CLOSING));
				}
			});
			mntmIzlaz.setMnemonic('I');
			mntmIzlaz.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q,
					InputEvent.ALT_MASK));
		}
		return mntmIzlaz;
	}

	private JMenu getMnSifarnici() {
		if (mnSifarnici == null) {
			mnSifarnici = new JMenu("Šifarnici");
			mnSifarnici.setMnemonic('O');
			mnSifarnici.add(getMntmOlimpijskeIgre());
			mnSifarnici.add(getMntmSportovi());
			mnSifarnici.add(getMntmDiscipline());
			mnSifarnici.add(getMntmSportisti());
			mnSifarnici.add(getMntmTakmicenja());
			mnSifarnici.add(getMntmRunde());
		}
		return mnSifarnici;
	}

	private JMenuItem getMntmOlimpijskeIgre() {
		if (mntmOlimpijskeIgre == null) {
			mntmOlimpijskeIgre = new JMenuItem("Olimpijske igre");
			mntmOlimpijskeIgre.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent arg0) {
					new OlimpijskeIgreFrame().setVisible(true);
				}
			});
			mntmOlimpijskeIgre.setMnemonic('O');
		}
		return mntmOlimpijskeIgre;
	}

	private JMenuItem getMntmSportovi() {
		if (mntmSportovi == null) {
			mntmSportovi = new JMenuItem("Sportovi");
			mntmSportovi.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					new SportoviFrame().setVisible(true);
				}
			});
			mntmSportovi.setMnemonic('P');
		}
		return mntmSportovi;
	}
	
	private JMenuItem getMntmDiscipline() {
		if (mntmDiscipline == null) {
			mntmDiscipline = new JMenuItem("Discipline");
			mntmDiscipline.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					new DisciplineFrame(false).setVisible(true);
				}
			});
			mntmDiscipline.setMnemonic('D');
		}
		return mntmDiscipline;
	}
	
	private JMenuItem getMntmSportisti() {
		if (mntmSportisti == null) {
			mntmSportisti = new JMenuItem("Sportisti");
			mntmSportisti.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					new UcesniciFrame(false).setVisible(true);
				}
			});
			mntmSportisti.setMnemonic('S');
		}
		return mntmSportisti;
	}
	
	private JMenuItem getMntmTakmicenja() {
		if (mntmTakmicenja == null) {
			mntmTakmicenja = new JMenuItem("Takmičenja");
			mntmTakmicenja.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					new TakmicenjaFrame(false).setVisible(true);
				}
			});
			mntmTakmicenja.setMnemonic('T');
		}
		return mntmTakmicenja;
	}
	
	private JMenuItem getMntmRunde() {
		if (mntmRunde == null) {
			mntmRunde = new JMenuItem("Runde");
			mntmRunde.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					new RundaFrame(false).setVisible(true);
				}
			});
			mntmRunde.setMnemonic('R');
		}
		return mntmRunde;
	}
	
	private JMenu getMnPrijava() {
		if (mnPrijava == null) {
			mnPrijava = new JMenu("Prijave");
			mnPrijava.setMnemonic('P');
			mnPrijava.add(getMntmPrijava());
		}
		return mnPrijava;
	}

	private JMenuItem getMntmPrijava() {
		if (mntmPrijava == null) {
			mntmPrijava = new JMenuItem("Prijave");
			mntmPrijava.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					new PrijaveFrame().setVisible(true);
				}
			});
			mntmPrijava.setMnemonic('P');
		}
		return mntmPrijava;
	}

	private JMenu getMnTakmicarskiNastup() {
		if (mnTakmicarskiNastup == null) {
			mnTakmicarskiNastup = new JMenu("Takmičarski nastupi");
			mnTakmicarskiNastup.setMnemonic('N');
			mnTakmicarskiNastup.add(getMntmTakmicarskiNastup());
		}
		return mnTakmicarskiNastup;
	}

	private JMenuItem getMntmTakmicarskiNastup() {
		if (mntmTakmicarskiNastup == null) {
			mntmTakmicarskiNastup = new JMenuItem("Takmičarski nastupi");
			mntmTakmicarskiNastup.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					new TakmicarskiNastupFrame().setVisible(true);
				}
			});
			mntmTakmicarskiNastup.setMnemonic('N');
		}
		return mntmTakmicarskiNastup;
	}

	private JMenu getMnIzvestaji() {
		if (mnIzvestaji == null) {
			mnIzvestaji = new JMenu("Izveštaji");
			mnIzvestaji.setMnemonic('I');
			mnIzvestaji.add(getMntmZavrseniNastupi());
		}
		return mnIzvestaji;
	}

	private JMenuItem getMntmZavrseniNastupi() {
		if (mntmZavrseniNastupi == null) {
			mntmZavrseniNastupi = new JMenuItem(
					"Pregled osvojenih medalja");
			mntmZavrseniNastupi.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					new IzvestajiFrame().setVisible(true);
				}
			});
			mntmZavrseniNastupi.setMnemonic('Z');
		}
		return mntmZavrseniNastupi;
	}
	
	
	private void prilagodiMeniPoTipuKomiteta() {
		TipOK tip = SessionContext.getInstance().getTipAktivnogKomiteta();
		if (tip != TipOK.MOK) {
			mnSifarnici.remove(mntmOlimpijskeIgre);
			mnSifarnici.remove(mntmSportovi);
			mnSifarnici.remove(mntmTakmicenja);
			mnSifarnici.remove(mntmDiscipline);
			mnSifarnici.remove(mntmRunde);
			menuBar.remove(mnTakmicarskiNastup);
		}
	}
	
}

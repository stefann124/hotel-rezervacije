package view;

import javax.swing.JFrame;
import net.miginfocom.swing.MigLayout;
import tables.TableCijenovnici;
import tables.TableKorisnici;
import tables.TableRezervacije;
import tables.TableSobe;

import java.awt.GridBagLayout;
import javax.swing.JLabel;
import java.awt.GridBagConstraints;
import javax.swing.JTextField;
import java.awt.Insets;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JToolBar;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.JSlider;
import javax.swing.JSeparator;
import javax.swing.JTree;
import javax.swing.tree.DefaultTreeModel;

import addWindows.DodatneUslugeDodaj;
import dostupnost.Dostupnost;
import enumi.VrstaKorisnika;
import izvjestajiFrames.IzvjestajiRezervacije;
import izvjestajiFrames.IzvjestajiSobarice;
import izvjestajiFrames.IzvjestajiSobe;
import loadovanje.GeneralLoader;

import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.JCheckBox;
import javax.swing.table.DefaultTableModel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import javax.swing.JComboBox;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;


public class MainFrame extends JFrame {
	private static final long serialVersionUID = 8456560429229699542L;
	
	protected JMenuBar menuBar;
	protected JMenu mnGlavniMeni;
	protected JMenuItem mntmListaKorisnika;
	protected JMenuItem mntmListaSoba;
	protected JMenuItem mntmListaRezervacija;
	protected JMenuItem mntmListaCjenovnika;
	protected JFrame mainFrame = this;
	private JMenuItem mntmPrikaziUsluge;
	private JMenuItem mntmLogOut;
	private JMenu mnPodaci;
	private JMenuItem mntmSacuvaj;
	private JMenuItem mntmUcitaj;
	private JMenu mnIzvjestaji;
	private JMenuItem mntmSobe;
	private JMenuItem mntmRezervacije;
	private JMenuItem mntmSobarice;
	
	

	public MainFrame() {
		
		
		setTitle("Meni");
		setSize(1400, 700);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setResizable(false);
		
		//LoginDialog.createLoginDialog(this);
		getContentPane().setLayout(new BorderLayout(0, 0));
		
		 menuBar = new JMenuBar();
		setJMenuBar(menuBar);
		
		 mnGlavniMeni = new JMenu("Glavni meni");
		menuBar.add(mnGlavniMeni);
		
		 mntmListaKorisnika = new JMenuItem("Prikazi korisnike");
		 
		mnGlavniMeni.add(mntmListaKorisnika);
		
		 mntmListaSoba = new JMenuItem("Prikazi Sobe");
		mnGlavniMeni.add(mntmListaSoba);
		
		 mntmListaRezervacija = new JMenuItem("Prikazi rezervacije");
		mnGlavniMeni.add(mntmListaRezervacija);
		
		 mntmListaCjenovnika = new JMenuItem("Prikazi cijenovnike");
		mnGlavniMeni.add(mntmListaCjenovnika);
		
		mntmPrikaziUsluge = new JMenuItem("Prikazi usluge");
		mnGlavniMeni.add(mntmPrikaziUsluge);
		
		mntmLogOut = new JMenuItem("Log out");
		mnGlavniMeni.add(mntmLogOut);
		
		mnPodaci = new JMenu("Podaci");
		menuBar.add(mnPodaci);
		
		mntmSacuvaj = new JMenuItem("Sacuvaj");
		mnPodaci.add(mntmSacuvaj);
		
		mntmUcitaj = new JMenuItem("Ucitaj");
		mnPodaci.add(mntmUcitaj);
		
		mnIzvjestaji = new JMenu("Izvjestaji");
		menuBar.add(mnIzvjestaji);
		
		mntmSobe = new JMenuItem("Sobe");
		mnIzvjestaji.add(mntmSobe);
		
		mntmRezervacije = new JMenuItem("Rezervacije");
		mnIzvjestaji.add(mntmRezervacije);
		
		mntmSobarice = new JMenuItem("Sobarice");
		mnIzvjestaji.add(mntmSobarice);
		System.out.println("MainFrame");
		
		initMenu();
		
		
		
		
	}
	
	private void initMenu() {
		this.mntmListaKorisnika.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				
				if(!Dostupnost.isAdmin()) {
					JOptionPane.showMessageDialog(null, "Nemate pristup ovom dijelu", "Error", JOptionPane.ERROR_MESSAGE);
					return;
				}
				
				
				TableKorisnici table = new TableKorisnici(mainFrame);
				table.setVisible(true);
				refreshTable();
			}
		});
		
		this.mntmListaRezervacija.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				
				if (!Dostupnost.isAdminOrRecepcioner()) {
					JOptionPane.showMessageDialog(null, "Nemate pristup ovom dijelu", "Error",
							JOptionPane.ERROR_MESSAGE);
					return;
				}
				
				TableRezervacije table = new TableRezervacije(mainFrame);
				table.setVisible(true);
				refreshTable();
			}
		});
		
		this.mntmListaSoba.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				
				if (!Dostupnost.isAdminOrRecepcioner()) {
					JOptionPane.showMessageDialog(null, "Nemate pristup ovom dijelu", "Error",
							JOptionPane.ERROR_MESSAGE);
					return;
				}
				
				TableSobe table = new TableSobe(mainFrame);
				table.setVisible(true);
				refreshTable();
			}
		});
		
		this.mntmListaCjenovnika.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				
				if(!Dostupnost.isAdmin()) {
					JOptionPane.showMessageDialog(null, "Nemate pristup ovom dijelu", "Error", JOptionPane.ERROR_MESSAGE);
					return;
				}
				
				TableCijenovnici table = new TableCijenovnici(mainFrame);
				table.setVisible(true);
				refreshTable();
			}
			
		});
		
		this.mntmPrikaziUsluge.addActionListener(new ActionListener() {
			
			
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				if(!Dostupnost.isAdmin()) {
					JOptionPane.showMessageDialog(null, "Nemate pristup ovom dijelu", "Error", JOptionPane.ERROR_MESSAGE);
					return;
				}
				
				
				DodatneUslugeDodaj table = new DodatneUslugeDodaj(mainFrame);
				table.setVisible(true);
				refreshTable();
			}
		});
		
		
		this.mntmLogOut.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				Dostupnost.getInstance().falseQuit(mainFrame);
				
			}
		});
		
		this.mntmSacuvaj.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				GeneralLoader.writeAll();
			}
		});
		
		this.mntmUcitaj.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				GeneralLoader.loadAll();
				refreshTable();
			}
		});
		
		this.mntmSobe.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				
				if (!Dostupnost.isAdminOrRecepcioner()) {
					JOptionPane.showMessageDialog(null, "Nemate pristup ovom dijelu", "Error",
							JOptionPane.ERROR_MESSAGE);
					return;
				}
				
				 IzvjestajiSobe izvjestajiSobe = new IzvjestajiSobe(mainFrame);
				 izvjestajiSobe.setVisible(true);
			}
		});
		
		this.mntmRezervacije.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				
				if (!Dostupnost.isAdminOrRecepcioner()) {
					JOptionPane.showMessageDialog(null, "Nemate pristup ovom dijelu", "Error",
							JOptionPane.ERROR_MESSAGE);
					return;
				}
				
				IzvjestajiRezervacije izvjestajiRezervacije = new IzvjestajiRezervacije(mainFrame);
				izvjestajiRezervacije.setVisible(true);
			}
		});
		
		this.mntmSobarice.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				if (!Dostupnost.isAdminOrRecepcioner()) {
					JOptionPane.showMessageDialog(null, "Nemate pristup ovom dijelu", "Error",
							JOptionPane.ERROR_MESSAGE);
					return;
				}
				 
				 IzvjestajiSobarice izvjestajiSobarice = new IzvjestajiSobarice(mainFrame);
				 izvjestajiSobarice.setVisible(true);
			}
		});
		
	}
	
	public void refreshTable() {
	}
	
	
}
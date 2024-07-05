package addWindows;

import javax.swing.JDialog;
import javax.swing.JFrame;

import entiteti.Osoba;
import java.awt.GridBagLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.GridBagConstraints;
import java.awt.Insets;
import javax.swing.JTextField;

import dostupnost.KorisniciDostupnost;

import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import enumi.Pol;
import enumi.VrstaKorisnika;
import projekat.OsobeDostupnost;
import tables.TableKorisnici;

import javax.swing.JSplitPane;
import javax.swing.JButton;

public class KorisnikDodaj extends JDialog {

	private JFrame parent;
	private Osoba osobaZaIzmenu = null;
	private String starkoKorisnickoIme = null;
	private JTextField Ime;
	private JTextField prezime;
	private JTextField korisnickoIme;
	private JTextField Lozinka;
	private JTextField datumRodjenja;
	private JTextField adresa;
	private JTextField telefon;
	private JTextField strucnaSprema;
	private JTextField staz;
	private JTextField plata;
	private JButton btnOdustani;
	private JButton btnIzvrsi;
	
	
	private JComboBox vrsta;
	private JComboBox pol;
	
	public KorisnikDodaj(JFrame parent, String staroKorisnickoIme) {
		super(parent, true);
		this.starkoKorisnickoIme = staroKorisnickoIme;
		this.parent = parent;
		this.setTitle("Dodavanje korisnika");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setLocationRelativeTo(null);
		setResizable(false);
		GridBagLayout gridBagLayout = new GridBagLayout();
		gridBagLayout.columnWidths = new int[]{0, 0, 211, 0, 0};
		gridBagLayout.rowHeights = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
		gridBagLayout.columnWeights = new double[]{0.0, 0.0, 1.0, 0.0, Double.MIN_VALUE};
		gridBagLayout.rowWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, Double.MIN_VALUE};
		getContentPane().setLayout(gridBagLayout);
		
		JLabel lblIme = new JLabel("Ime:");
		GridBagConstraints gbc_lblIme = new GridBagConstraints();
		gbc_lblIme.anchor = GridBagConstraints.EAST;
		gbc_lblIme.insets = new Insets(0, 0, 5, 5);
		gbc_lblIme.gridx = 1;
		gbc_lblIme.gridy = 1;
		getContentPane().add(lblIme, gbc_lblIme);
		
		Ime = new JTextField();
		GridBagConstraints gbc_ime = new GridBagConstraints();
		gbc_ime.insets = new Insets(0, 0, 5, 5);
		gbc_ime.fill = GridBagConstraints.HORIZONTAL;
		gbc_ime.gridx = 2;
		gbc_ime.gridy = 1;
		getContentPane().add(Ime, gbc_ime);
		Ime.setColumns(10);
		
		JLabel lblPrezime = new JLabel("Prezime:");
		GridBagConstraints gbc_lblPrezime = new GridBagConstraints();
		gbc_lblPrezime.anchor = GridBagConstraints.EAST;
		gbc_lblPrezime.insets = new Insets(0, 0, 5, 5);
		gbc_lblPrezime.gridx = 1;
		gbc_lblPrezime.gridy = 2;
		getContentPane().add(lblPrezime, gbc_lblPrezime);
		
		prezime = new JTextField();
		GridBagConstraints gbc_prezime = new GridBagConstraints();
		gbc_prezime.insets = new Insets(0, 0, 5, 5);
		gbc_prezime.fill = GridBagConstraints.HORIZONTAL;
		gbc_prezime.gridx = 2;
		gbc_prezime.gridy = 2;
		getContentPane().add(prezime, gbc_prezime);
		prezime.setColumns(10);
		
		JLabel lblKorisnickoIme = new JLabel("Korisnicko Ime:");
		GridBagConstraints gbc_lblKorisnickoIme = new GridBagConstraints();
		gbc_lblKorisnickoIme.anchor = GridBagConstraints.EAST;
		gbc_lblKorisnickoIme.insets = new Insets(0, 0, 5, 5);
		gbc_lblKorisnickoIme.gridx = 1;
		gbc_lblKorisnickoIme.gridy = 3;
		getContentPane().add(lblKorisnickoIme, gbc_lblKorisnickoIme);
		
		korisnickoIme = new JTextField();
		GridBagConstraints gbc_korisnickoIme = new GridBagConstraints();
		gbc_korisnickoIme.insets = new Insets(0, 0, 5, 5);
		gbc_korisnickoIme.fill = GridBagConstraints.HORIZONTAL;
		gbc_korisnickoIme.gridx = 2;
		gbc_korisnickoIme.gridy = 3;
		getContentPane().add(korisnickoIme, gbc_korisnickoIme);
		korisnickoIme.setColumns(10);
		
		JLabel llbozinka = new JLabel("Lozinka:");
		GridBagConstraints gbc_llbozinka = new GridBagConstraints();
		gbc_llbozinka.anchor = GridBagConstraints.EAST;
		gbc_llbozinka.insets = new Insets(0, 0, 5, 5);
		gbc_llbozinka.gridx = 1;
		gbc_llbozinka.gridy = 4;
		getContentPane().add(llbozinka, gbc_llbozinka);
		
		Lozinka = new JTextField();
		GridBagConstraints gbc_lozinka = new GridBagConstraints();
		gbc_lozinka.insets = new Insets(0, 0, 5, 5);
		gbc_lozinka.fill = GridBagConstraints.HORIZONTAL;
		gbc_lozinka.gridx = 2;
		gbc_lozinka.gridy = 4;
		getContentPane().add(Lozinka, gbc_lozinka);
		Lozinka.setColumns(10);
		
		JLabel lbdatumRodjenja = new JLabel("Datum rodjenja:");
		GridBagConstraints gbc_lbdatumRodjenja = new GridBagConstraints();
		gbc_lbdatumRodjenja.anchor = GridBagConstraints.EAST;
		gbc_lbdatumRodjenja.insets = new Insets(0, 0, 5, 5);
		gbc_lbdatumRodjenja.gridx = 1;
		gbc_lbdatumRodjenja.gridy = 5;
		getContentPane().add(lbdatumRodjenja, gbc_lbdatumRodjenja);
		
		datumRodjenja = new JTextField();
		GridBagConstraints gbc_datumRodjenja = new GridBagConstraints();
		gbc_datumRodjenja.insets = new Insets(0, 0, 5, 5);
		gbc_datumRodjenja.fill = GridBagConstraints.HORIZONTAL;
		gbc_datumRodjenja.gridx = 2;
		gbc_datumRodjenja.gridy = 5;
		getContentPane().add(datumRodjenja, gbc_datumRodjenja);
		datumRodjenja.setColumns(10);
		
		JLabel lblPol = new JLabel("Pol:");
		GridBagConstraints gbc_lblPol = new GridBagConstraints();
		gbc_lblPol.anchor = GridBagConstraints.EAST;
		gbc_lblPol.insets = new Insets(0, 0, 5, 5);
		gbc_lblPol.gridx = 1;
		gbc_lblPol.gridy = 6;
		getContentPane().add(lblPol, gbc_lblPol);
		
		 pol = new JComboBox();
		pol.setModel(new DefaultComboBoxModel(Pol.values()));
		GridBagConstraints gbc_pol = new GridBagConstraints();
		gbc_pol.insets = new Insets(0, 0, 5, 5);
		gbc_pol.fill = GridBagConstraints.HORIZONTAL;
		gbc_pol.gridx = 2;
		gbc_pol.gridy = 6;
		getContentPane().add(pol, gbc_pol);
		
		JLabel lblAdresa = new JLabel("Adresa:");
		GridBagConstraints gbc_lblAdresa = new GridBagConstraints();
		gbc_lblAdresa.anchor = GridBagConstraints.EAST;
		gbc_lblAdresa.insets = new Insets(0, 0, 5, 5);
		gbc_lblAdresa.gridx = 1;
		gbc_lblAdresa.gridy = 7;
		getContentPane().add(lblAdresa, gbc_lblAdresa);
		
		adresa = new JTextField();
		GridBagConstraints gbc_adresa = new GridBagConstraints();
		gbc_adresa.insets = new Insets(0, 0, 5, 5);
		gbc_adresa.fill = GridBagConstraints.HORIZONTAL;
		gbc_adresa.gridx = 2;
		gbc_adresa.gridy = 7;
		getContentPane().add(adresa, gbc_adresa);
		adresa.setColumns(10);
		
		JLabel lblTelefon = new JLabel("Telefon:");
		GridBagConstraints gbc_lblTelefon = new GridBagConstraints();
		gbc_lblTelefon.anchor = GridBagConstraints.EAST;
		gbc_lblTelefon.insets = new Insets(0, 0, 5, 5);
		gbc_lblTelefon.gridx = 1;
		gbc_lblTelefon.gridy = 8;
		getContentPane().add(lblTelefon, gbc_lblTelefon);
		
		telefon = new JTextField();
		GridBagConstraints gbc_telefon = new GridBagConstraints();
		gbc_telefon.insets = new Insets(0, 0, 5, 5);
		gbc_telefon.fill = GridBagConstraints.HORIZONTAL;
		gbc_telefon.gridx = 2;
		gbc_telefon.gridy = 8;
		getContentPane().add(telefon, gbc_telefon);
		telefon.setColumns(10);
		
		JLabel lblVrsta = new JLabel("Vrsta:");
		GridBagConstraints gbc_lblVrsta = new GridBagConstraints();
		gbc_lblVrsta.anchor = GridBagConstraints.EAST;
		gbc_lblVrsta.insets = new Insets(0, 0, 5, 5);
		gbc_lblVrsta.gridx = 1;
		gbc_lblVrsta.gridy = 9;
		getContentPane().add(lblVrsta, gbc_lblVrsta);
		
		 vrsta = new JComboBox();
		vrsta.setModel(new DefaultComboBoxModel(VrstaKorisnika.values()));
		GridBagConstraints gbc_vrsta = new GridBagConstraints();
		gbc_vrsta.insets = new Insets(0, 0, 5, 5);
		gbc_vrsta.fill = GridBagConstraints.HORIZONTAL;
		gbc_vrsta.gridx = 2;
		gbc_vrsta.gridy = 9;
		getContentPane().add(vrsta, gbc_vrsta);
		
		JLabel lblStrucnaSprema = new JLabel("Strucna Sprema:");
		GridBagConstraints gbc_lblStrucnaSprema = new GridBagConstraints();
		gbc_lblStrucnaSprema.anchor = GridBagConstraints.EAST;
		gbc_lblStrucnaSprema.insets = new Insets(0, 0, 5, 5);
		gbc_lblStrucnaSprema.gridx = 1;
		gbc_lblStrucnaSprema.gridy = 10;
		getContentPane().add(lblStrucnaSprema, gbc_lblStrucnaSprema);
		
		strucnaSprema = new JTextField();
		GridBagConstraints gbc_strucnaSprema = new GridBagConstraints();
		gbc_strucnaSprema.insets = new Insets(0, 0, 5, 5);
		gbc_strucnaSprema.fill = GridBagConstraints.HORIZONTAL;
		gbc_strucnaSprema.gridx = 2;
		gbc_strucnaSprema.gridy = 10;
		getContentPane().add(strucnaSprema, gbc_strucnaSprema);
		strucnaSprema.setColumns(10);
		
		JLabel lblStaz = new JLabel("Staz:");
		GridBagConstraints gbc_lblStaz = new GridBagConstraints();
		gbc_lblStaz.anchor = GridBagConstraints.EAST;
		gbc_lblStaz.insets = new Insets(0, 0, 5, 5);
		gbc_lblStaz.gridx = 1;
		gbc_lblStaz.gridy = 11;
		getContentPane().add(lblStaz, gbc_lblStaz);
		
		staz = new JTextField();
		GridBagConstraints gbc_staz = new GridBagConstraints();
		gbc_staz.insets = new Insets(0, 0, 5, 5);
		gbc_staz.fill = GridBagConstraints.HORIZONTAL;
		gbc_staz.gridx = 2;
		gbc_staz.gridy = 11;
		getContentPane().add(staz, gbc_staz);
		staz.setColumns(10);
		
		JLabel lblPlata_1 = new JLabel("Plata:");
		GridBagConstraints gbc_lblPlata_1 = new GridBagConstraints();
		gbc_lblPlata_1.anchor = GridBagConstraints.EAST;
		gbc_lblPlata_1.insets = new Insets(0, 0, 5, 5);
		gbc_lblPlata_1.gridx = 1;
		gbc_lblPlata_1.gridy = 12;
		getContentPane().add(lblPlata_1, gbc_lblPlata_1);
		
		plata = new JTextField();
		GridBagConstraints gbc_plata = new GridBagConstraints();
		gbc_plata.insets = new Insets(0, 0, 5, 5);
		gbc_plata.fill = GridBagConstraints.HORIZONTAL;
		gbc_plata.gridx = 2;
		gbc_plata.gridy = 12;
		getContentPane().add(plata, gbc_plata);
		plata.setColumns(10);
		
		JSplitPane splitPane = new JSplitPane();
		GridBagConstraints gbc_splitPane = new GridBagConstraints();
		gbc_splitPane.insets = new Insets(0, 0, 5, 5);
		gbc_splitPane.fill = GridBagConstraints.BOTH;
		gbc_splitPane.gridx = 2;
		gbc_splitPane.gridy = 13;
		getContentPane().add(splitPane, gbc_splitPane);
		
		 btnOdustani = new JButton("Odustani");
		splitPane.setLeftComponent(btnOdustani);
		
		 btnIzvrsi = new JButton("Izvrsi");
		splitPane.setRightComponent(btnIzvrsi);
		
		
		
		
		pack();
		initButtons();
	}
	
	public void initButtons() {
		btnOdustani.addActionListener(e -> dispose());
		
		btnIzvrsi.addActionListener(e -> {
			boolean dodavanje = true;
			
			if(starkoKorisnickoIme == null) {
			 dodavanje = KorisniciDostupnost.getInstance().addOsoba(Ime.getText(), prezime.getText(), (Pol)pol.getSelectedItem(), datumRodjenja.getText(), telefon.getText(), 
					adresa.getText(), korisnickoIme.getText(), Lozinka.getText(), strucnaSprema.getText(), 
					staz.getText(), plata.getText(), (VrstaKorisnika)vrsta.getSelectedItem());
			 }else {
				 dodavanje = KorisniciDostupnost.getInstance().editOsoba( Ime.getText(), prezime.getText(), (Pol)pol.getSelectedItem(), datumRodjenja.getText(), telefon.getText(), 
                            adresa.getText(), korisnickoIme.getText(), Lozinka.getText(), strucnaSprema.getText(), 
                            staz.getText(), plata.getText(), (VrstaKorisnika)vrsta.getSelectedItem(), starkoKorisnickoIme);
             }
			 
			if (dodavanje == false) {
				JOptionPane.showMessageDialog(null, "Molimo vas provjerite unos", "Error", JOptionPane.ERROR_MESSAGE);
			}else {
				//((TableKorisnici) parent).initTable();
				dispose();
			}
			
			
		});
	}
	
	public void initValues() {
		Osoba osoba = OsobeDostupnost.getInstance().vratiOsobu(starkoKorisnickoIme);
		if (osoba != null) {
			Ime.setText(osoba.getIme());
			prezime.setText(osoba.getPrezime());
			korisnickoIme.setText(osoba.getKorisnickoIme());
			Lozinka.setText(osoba.getLozinka());
			datumRodjenja.setText(osoba.getDate().toString());
			adresa.setText(osoba.getAdresa());
			telefon.setText(osoba.getTelefon());
			vrsta.setSelectedItem(osoba.getVrsta());
			pol.setSelectedItem(osoba.getPol());
			
			if (osoba.getVrsta() == VrstaKorisnika.SOBARICA || osoba.getVrsta() == VrstaKorisnika.RECEPCIONER
					|| osoba.getVrsta() == VrstaKorisnika.ADMINISTRATOR) {
				strucnaSprema.setText(((entiteti.Radnik) osoba).getStrucnaSprema());
				staz.setText(Integer.toString(((entiteti.Radnik) osoba).getStaz()));
				plata.setText(Integer.toString(((entiteti.Radnik) osoba).getPlata()));
			}
		}
	}
	
}

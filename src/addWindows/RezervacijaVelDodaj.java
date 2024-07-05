package addWindows;

import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.ArrayList;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import dostupnost.Dostupnost;
import dostupnost.RezervacijaDostupnost;
import entiteti.Rezervacija;
import enumi.Dusluge;
import enumi.TipSobe;
import projekat.DodatneUsluge;
import projekat.Rezervacije;
import tables.TableRezervacije;
import view.GuestFrame;

public class RezervacijaVelDodaj extends JDialog {
	private static final long serialVersionUID = 5L;
	private Rezervacija rezervacija;
	private JFrame parent;
	private Rezervacija rezervacijaZaIzmenu = null;
	private JTextField datumKraja;
	private JTextField datumPocetka;
	private String checked = "";
	private JButton btnOdaberi;
	private JButton btnOdustani;
	private JButton btnNapravi;
	JComboBox comboBox;
	private JTextField korisnickoIme;
	private int ID;
	
	
	
	public RezervacijaVelDodaj(JFrame parent, int ID) {
		super(parent, true);
		this.parent = parent;
		this.setTitle("Nova rezervacija");
		this.ID = ID;
		
		
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setLocationRelativeTo(null);
		setResizable(false);
		
		GridBagLayout gridBagLayout = new GridBagLayout();
		gridBagLayout.columnWidths = new int[]{0, 0, 0, 0, 0, 0, 0};
		gridBagLayout.rowHeights = new int[]{0, 29, 29, 29, 0, 29, 0, 0, 0, 0, 0, 0, 0, 0, 0};
		gridBagLayout.columnWeights = new double[]{0.0, 1.0, 0.0, 1.0, 1.0, 0.0, Double.MIN_VALUE};
		gridBagLayout.rowWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 1.0, 1.0, 0.0, 0.0, Double.MIN_VALUE};
		getContentPane().setLayout(gridBagLayout);
		
		JLabel lblKorisnickoIme = new JLabel("Korisnicko Ime:");
		GridBagConstraints gbc_lblKorisnickoIme = new GridBagConstraints();
		gbc_lblKorisnickoIme.insets = new Insets(0, 0, 5, 5);
		gbc_lblKorisnickoIme.gridx = 1;
		gbc_lblKorisnickoIme.gridy = 1;
		getContentPane().add(lblKorisnickoIme, gbc_lblKorisnickoIme);
		
		korisnickoIme = new JTextField();
		GridBagConstraints gbc_korisnickoIme = new GridBagConstraints();
		gbc_korisnickoIme.gridwidth = 2;
		gbc_korisnickoIme.insets = new Insets(0, 0, 5, 5);
		gbc_korisnickoIme.fill = GridBagConstraints.BOTH;
		gbc_korisnickoIme.gridx = 3;
		gbc_korisnickoIme.gridy = 1;
		getContentPane().add(korisnickoIme, gbc_korisnickoIme);
		korisnickoIme.setColumns(10);
		
		JLabel lblNewLabel = new JLabel("Datum pocetka:");
		GridBagConstraints gbc_lblNewLabel = new GridBagConstraints();
		gbc_lblNewLabel.anchor = GridBagConstraints.WEST;
		gbc_lblNewLabel.insets = new Insets(0, 0, 5, 5);
		gbc_lblNewLabel.gridx = 1;
		gbc_lblNewLabel.gridy = 2;
		getContentPane().add(lblNewLabel, gbc_lblNewLabel);
		
		datumPocetka = new JTextField();
		GridBagConstraints gbc_datumPocetka = new GridBagConstraints();
		gbc_datumPocetka.gridwidth = 2;
		gbc_datumPocetka.insets = new Insets(0, 0, 5, 5);
		gbc_datumPocetka.fill = GridBagConstraints.BOTH;
		gbc_datumPocetka.gridx = 3;
		gbc_datumPocetka.gridy = 2;
		getContentPane().add(datumPocetka, gbc_datumPocetka);
		datumPocetka.setColumns(10);
		
		JLabel lblDatumKraja = new JLabel("Datum kraja:");
		GridBagConstraints gbc_lblDatumKraja = new GridBagConstraints();
		gbc_lblDatumKraja.insets = new Insets(0, 0, 5, 5);
		gbc_lblDatumKraja.anchor = GridBagConstraints.WEST;
		gbc_lblDatumKraja.gridx = 1;
		gbc_lblDatumKraja.gridy = 3;
		getContentPane().add(lblDatumKraja, gbc_lblDatumKraja);
		
		datumKraja = new JTextField();
		GridBagConstraints gbc_datumKraja = new GridBagConstraints();
		gbc_datumKraja.gridwidth = 2;
		gbc_datumKraja.insets = new Insets(0, 0, 5, 5);
		gbc_datumKraja.fill = GridBagConstraints.BOTH;
		gbc_datumKraja.gridx = 3;
		gbc_datumKraja.gridy = 3;
		getContentPane().add(datumKraja, gbc_datumKraja);
		datumKraja.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("Tip Sobe:");
		GridBagConstraints gbc_lblNewLabel_1 = new GridBagConstraints();
		gbc_lblNewLabel_1.insets = new Insets(0, 0, 5, 5);
		gbc_lblNewLabel_1.anchor = GridBagConstraints.WEST;
		gbc_lblNewLabel_1.gridx = 1;
		gbc_lblNewLabel_1.gridy = 5;
		getContentPane().add(lblNewLabel_1, gbc_lblNewLabel_1);
		
		 comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(TipSobe.values()));
		GridBagConstraints gbc_comboBox = new GridBagConstraints();
		gbc_comboBox.gridwidth = 2;
		gbc_comboBox.insets = new Insets(0, 0, 5, 5);
		gbc_comboBox.fill = GridBagConstraints.HORIZONTAL;
		gbc_comboBox.gridx = 3;
		gbc_comboBox.gridy = 5;
		getContentPane().add(comboBox, gbc_comboBox);
		
		JLabel lblUsluge_1 = new JLabel("Usluge:");
		GridBagConstraints gbc_lblUsluge_1 = new GridBagConstraints();
		gbc_lblUsluge_1.insets = new Insets(0, 0, 5, 5);
		gbc_lblUsluge_1.gridx = 1;
		gbc_lblUsluge_1.gridy = 7;
		getContentPane().add(lblUsluge_1, gbc_lblUsluge_1);
		
		 btnOdaberi = new JButton("Odaberi");
		GridBagConstraints gbc_btnOdaberi = new GridBagConstraints();
		gbc_btnOdaberi.insets = new Insets(0, 0, 5, 5);
		gbc_btnOdaberi.gridx = 3;
		gbc_btnOdaberi.gridy = 7;
		getContentPane().add(btnOdaberi, gbc_btnOdaberi);
		
		
		 btnOdustani = new JButton("Odustani");
		GridBagConstraints gbc_btnOdustani = new GridBagConstraints();
		gbc_btnOdustani.anchor = GridBagConstraints.EAST;
		gbc_btnOdustani.insets = new Insets(0, 0, 5, 5);
		gbc_btnOdustani.gridx = 3;
		gbc_btnOdustani.gridy = 12;
		getContentPane().add(btnOdustani, gbc_btnOdustani);
		
		 btnNapravi = new JButton("Napravi");
		GridBagConstraints gbc_btnNapravi = new GridBagConstraints();
		gbc_btnNapravi.insets = new Insets(0, 0, 5, 5);
		gbc_btnNapravi.gridx = 4;
		gbc_btnNapravi.gridy = 12;
		getContentPane().add(btnNapravi, gbc_btnNapravi);
		
		
		initGUI();
		
		addDataPickers();
		
		
		pack();
		initValues();

	}


	private void initGUI() {
		
		btnOdaberi.addActionListener(e -> {
			addUslugePanel().setVisible(true);
			
		});
		btnOdustani.addActionListener(e -> {
			dispose();
		});
		
		btnNapravi.addActionListener(e -> {
			
			String pocetak = datumPocetka.getText();
			String kraj = datumKraja.getText();
			TipSobe tipSobe =  (TipSobe) comboBox.getSelectedItem();
			String korisnickoIme = this.korisnickoIme.getText();
			boolean uspjesno = true;
			
			if(this.ID == -1) {
				uspjesno = RezervacijaDostupnost.getInstance().napraviRezervaciju(korisnickoIme, pocetak, kraj, tipSobe, checked);
			}else {
				uspjesno = RezervacijaDostupnost.getInstance().editujRezervaciju(this.ID, korisnickoIme, pocetak, kraj, tipSobe, checked);
            }
			
		if(!uspjesno) {
			JOptionPane.showMessageDialog(this, "Greska pri unosu podataka", "Greska", JOptionPane.ERROR_MESSAGE);
		}else {
			((TableRezervacije)parent).initTable();
			dispose();
		}
			
			
			
		});
		
		
		
	}
	
	private void initValues() {
		if (this.ID != -1) {
			rezervacijaZaIzmenu = Rezervacije.getInstance().vratiPoID(this.ID);
		}
		
		if (rezervacijaZaIzmenu != null) {
			korisnickoIme.setText(rezervacijaZaIzmenu.getKorisnickoIme());
			datumPocetka.setText(rezervacijaZaIzmenu.getDatumPocetka().toString());
			datumKraja.setText(rezervacijaZaIzmenu.getDatumKraja().toString());
			comboBox.setSelectedItem(rezervacijaZaIzmenu.getTip());
			checked = RezervacijaDostupnost.getInstance().DuslugeUString(rezervacijaZaIzmenu.getUsluge());
		}
	}
	
	private void addDataPickers() {
		
		
		
			
		
    }
	
	
	
	private JDialog addUslugePanel() {
		
		JDialog frame = new JDialog(this,true);
		frame.setTitle("Odaberite usluge");
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		frame.setLocationRelativeTo(null);
		frame.setResizable(false);
		frame.setMinimumSize(getMinimumSize());
		
		
		
		ArrayList<JCheckBox> checkBoxes = new ArrayList<>();
		JPanel panel = new JPanel();
		panel.setLayout(new FlowLayout());
		
		for (Dusluge usluga : DodatneUsluge.getInstance().vratiUsluge()) {
			JCheckBox checkBox = new JCheckBox(usluga.toString());
			checkBox.setSelected(false);
			String name = usluga.toString();
			checkBox.setName(name);
			panel.add(checkBox);
			checkBoxes.add(checkBox);
			
			
				
			}
			
			JButton btnConfirm = new JButton("Potvrdi");
			JButton btnCancel = new JButton("Odustani");
			
			btnConfirm.addActionListener(e -> {
				checked = "";
				for (JCheckBox cb : checkBoxes) {
					if (cb.isSelected()) {
						checked += cb.getName() + ",";
					}
				}
				
				if(checked.length() > 0) {
				checked = checked.substring(0, checked.length() - 1);
				System.out.println(checked);}
				frame.dispose();
			}); //evo gdje se cuva sta je selektovano od dodatnih usluga, ovo valja iskoristiti
			
			
			btnCancel.addActionListener(e -> {
				//close the window
				frame.dispose();
			});

			panel.add(btnConfirm);
			panel.add(btnCancel);
			
		
			frame.getContentPane().add(panel);
			pack();
		return frame;
		
	}
	
	
	
	

}

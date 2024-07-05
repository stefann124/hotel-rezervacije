package view;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import net.miginfocom.swing.MigLayout;
import projekat.Korisnici;
import projekat.Rezervacije;
import projekat.Sobe;

import javax.swing.AbstractButton;
import javax.swing.JButton;
import javax.swing.JTable;

import addWindows.KorisnikDodaj;
import addWindows.RezervacijaDodaj;

import java.awt.FlowLayout;
import java.awt.GridBagLayout;
import javax.swing.JScrollPane;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import dostupnost.Dostupnost;
import dostupnost.KorisniciDostupnost;
import enumi.Status;
import enumi.Zauzetost;

public class AdminFrame extends MainFrame {
	private static final long serialVersionUID = 1L;
	private JTable table;
	private JButton btnDodajKorisnika;
	private GridBagLayout gridBagLayout;
	private JButton btnUkloniKorisnika;
	private JFrame thisOne = this;
	
	
	public AdminFrame() {
	
		super();
		
		setTitle("Admin Frame");
		
		
		 gridBagLayout = new GridBagLayout();
		gridBagLayout.columnWidths = new int[]{30, 0, 0, 0, 0, 0, 0, 0, 0, 0};
		gridBagLayout.rowHeights = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
		gridBagLayout.columnWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, Double.MIN_VALUE};
		gridBagLayout.rowWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, Double.MIN_VALUE};
		getContentPane().setLayout(gridBagLayout);
		
		 btnDodajKorisnika = new JButton("Dodaj");
		GridBagConstraints gbc_btnDodajKorisnika = new GridBagConstraints();
		gbc_btnDodajKorisnika.gridwidth = 2;
		gbc_btnDodajKorisnika.insets = new Insets(0, 0, 5, 5);
		gbc_btnDodajKorisnika.gridx = 1;
		gbc_btnDodajKorisnika.gridy = 6;
		getContentPane().add(btnDodajKorisnika, gbc_btnDodajKorisnika);
		
		btnUkloniKorisnika = new JButton("Ukloni");
		GridBagConstraints gbc_btnUkloniKorisnika = new GridBagConstraints();
		gbc_btnUkloniKorisnika.insets = new Insets(0, 0, 5, 5);
		gbc_btnUkloniKorisnika.gridx = 3;
		gbc_btnUkloniKorisnika.gridy = 6;
		getContentPane().add(btnUkloniKorisnika, gbc_btnUkloniKorisnika);
		
		JScrollPane scrollPane = new JScrollPane();
		GridBagConstraints gbc_scrollPane = new GridBagConstraints();
		gbc_scrollPane.gridheight = 10;
		gbc_scrollPane.gridwidth = 8;
		gbc_scrollPane.fill = GridBagConstraints.BOTH;
		gbc_scrollPane.gridx = 1;
		gbc_scrollPane.gridy = 7;
		getContentPane().add(scrollPane, gbc_scrollPane);
		
		table = new JTable();
		scrollPane.setViewportView(table);
		
		
		
		setbuttons();
		
		
		for (int i = 0; i < gridBagLayout.columnWidths.length; i++) {
			gridBagLayout.columnWidths[i] = 30;
		}
		for (int i = 0; i < gridBagLayout.rowHeights.length; i++) {
			gridBagLayout.rowHeights[i] = 30;
		}
		
		
		table.setDefaultEditor(Object.class, null);
		
		initTable();
		
		
		
		
	}
	
	
	
	public void setbuttons() {
		AbstractButton button = null;
		
		
		btnDodajKorisnika.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				
				
				KorisnikDodaj korisnikDodaj = new KorisnikDodaj(thisOne, null);
				korisnikDodaj.setVisible(true);
				initTable();
			}

		});
		btnUkloniKorisnika.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				int row = table.getSelectedRow();
				if (row == -1) {
					JOptionPane.showMessageDialog(thisOne, "Morate selektovati red u tabeli", "Greska", JOptionPane.WARNING_MESSAGE);
					return;
	    			
				}
				
				Korisnici.getInstance().UkloniOsobuPoKimenu((String) table.getValueAt(row, 2));
				initTable();
			}
		});
	}
    
	private JFrame getFrame() {
		return this;
	}
	
	//ZA UPDAJTOVANJE TABLE
	public void initTable() {
		table.setModel(new javax.swing.table.DefaultTableModel(
                KorisniciDostupnost.getInstance().SviKorisniciZaTabelu(),
                new String[] { "Ime", "Prezime", "Korisnicko Ime", "Lozinka", "Datum rodjenja", "Pol", "Adresa", "Telefon", "Vrsta", "Strucna sprema", "Staz", "Plata"  }));
    }
	
	//Override one za refreshovanje nakon zatvaranja ekstra prozora
	@Override
	public void refreshTable() {
		initTable();
	}
	
	
}
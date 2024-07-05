package tables;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

import addWindows.KorisnikDodaj;
import dostupnost.KorisniciDostupnost;
import projekat.Korisnici;

public class TableKorisnici extends MainTable {
	
	private static final long serialVersionUID = 1L;
	private JFrame parentFrame;
	private TableKorisnici thisOne = this;

	public TableKorisnici(JFrame parentFrame) {
		super(parentFrame);
		this.parentFrame = parentFrame;
		
		
		initTable();
		setButtons();
	}
	
	@Override
	public void initTable() {
		table.setModel(new javax.swing.table.DefaultTableModel(
                KorisniciDostupnost.getInstance().SviKorisniciZaTabelu(),
                new String[] { "Ime", "Prezime", "Korisnicko Ime", "Lozinka", "Datum rodjenja", "Pol", "Adresa", "Telefon", "Vrsta", "Strucna sprema", "Staz", "Plata"  }));
    }
	
	

	public void setButtons() {
		btnNewButton.addActionListener(e -> {
			KorisnikDodaj korisnikDodaj = new KorisnikDodaj(thisOne, null);
			korisnikDodaj.setVisible(true);
			initTable();
		});

		btnNewButton_1.addActionListener(e -> {
			int row = table.getSelectedRow();
			if (row == -1) {
				JOptionPane.showMessageDialog(thisOne, "Morate selektovati red u tabeli", "Greska", JOptionPane.WARNING_MESSAGE);
				return;
    			
			}
			String staroKorisnickoIme = (String) table.getValueAt(row, 2);
			KorisnikDodaj korisnikDodaj = new KorisnikDodaj(thisOne, staroKorisnickoIme);
			korisnikDodaj.initValues();
			korisnikDodaj.setVisible(true);
			initTable();
		});

		btnNewButton_2.addActionListener(e -> {
			int row = table.getSelectedRow();
			if (row == -1) {
				JOptionPane.showMessageDialog(thisOne, "Morate selektovati red u tabeli", "Greska", JOptionPane.WARNING_MESSAGE);
				return;
    			
			}
			
			Korisnici.getInstance().UkloniOsobuPoKimenu((String) table.getValueAt(row, 2));
			initTable();
			
		});
	}
	
}



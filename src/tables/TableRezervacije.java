package tables;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.RowSorter;
import javax.swing.SortOrder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;

import addWindows.KorisnikDodaj;
import addWindows.RezervacijaVelDodaj;
import addWindows.RezervacijeFilter;
import dostupnost.KorisniciDostupnost;
import dostupnost.RezervacijaDostupnost;
import projekat.Korisnici;
import projekat.Rezervacije;

import javax.swing.JButton;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;

import enumi.Dusluge;
import enumi.Status;
import enumi.TipSobe;

public class TableRezervacije extends MainTable{

	private static final long serialVersionUID = 1L;
	private JFrame parentFrame;
	private TableRezervacije thisOne = this;
	JButton btnPotvrdi2;
	JButton btnOdbij;
	JButton btnFiltriraj;
	TableRowSorter<TableModel> sorter;

	public TableRezervacije(JFrame parentFrame) {
		super(parentFrame);
		this.parentFrame = parentFrame;
		 
		  btnFiltriraj = new JButton("Filtriraj");
		 GridBagConstraints gbc_btnFiltriraj = new GridBagConstraints();
		 gbc_btnFiltriraj.insets = new Insets(0, 0, 5, 5);
		 gbc_btnFiltriraj.gridx = 5;
		 gbc_btnFiltriraj.gridy = 1;
		 getContentPane().add(btnFiltriraj, gbc_btnFiltriraj);
		 btnPotvrdi2 = new JButton("Potvrdi");
		GridBagConstraints gbc_btnPotvrdi2 = new GridBagConstraints();
		gbc_btnPotvrdi2.insets = new Insets(0, 0, 5, 5);
		gbc_btnPotvrdi2.gridx = 4;
		gbc_btnPotvrdi2.gridy = 2;
		getContentPane().add(btnPotvrdi2, gbc_btnPotvrdi2);
		
		 btnOdbij = new JButton("Odbij");
		GridBagConstraints gbc_btnOdbij = new GridBagConstraints();
		gbc_btnOdbij.fill = GridBagConstraints.HORIZONTAL;
		gbc_btnOdbij.insets = new Insets(0, 0, 5, 5);
		gbc_btnOdbij.gridx = 5;
		gbc_btnOdbij.gridy = 2;
		getContentPane().add(btnOdbij, gbc_btnOdbij);
		
		//inicijalizacija sortera
		//sorter = new TableRowSorter<TableModel>(table.getModel());
		//table.setRowSorter(sorter);
		
		
		
		
		initTable();
		setButtons();
	}
	
	@Override
	public void initTable() {
		table.setModel(new javax.swing.table.DefaultTableModel(
                RezervacijaDostupnost.getInstance().vratiSveRezervacijeZaTablu(),
                new String[] { "Korisnicko Ime", "Pocetak", "Kraj", "Tip Sobe", "Usluge", "Cijena", "Status", "ID", "ID Sobe"}));
		
		
		
		 
    }
	
	

	public void setButtons() {
		btnNewButton.addActionListener(e -> {
			RezervacijaVelDodaj rezervacijaVelDodaj = new RezervacijaVelDodaj(thisOne, -1);
			rezervacijaVelDodaj.setVisible(true);
			System.out.println("Edit JAK pressed");
		});

		btnNewButton_1.addActionListener(e -> {
			int row = table.getSelectedRow();
			if (row == -1) {
				JOptionPane.showMessageDialog(null, "Morate selektovati red u tabeli", "Greska", JOptionPane.WARNING_MESSAGE);
				return;
			}
			RezervacijaVelDodaj rezervacijaVelDodaj = new RezervacijaVelDodaj(thisOne, (int) table.getValueAt(row, 7));
			rezervacijaVelDodaj.setVisible(true);
			
			System.out.println("Edit button pressed");
		});
		
		
		
		

		btnNewButton_2.addActionListener(e -> {
			int row = table.getSelectedRow();
			if (row == -1) {
				JOptionPane.showMessageDialog(null, "Morate selektovati red u tabeli", "Greska", JOptionPane.WARNING_MESSAGE);
				return;
				
    			
			}
			
			int ID = (int) table.getValueAt(row, 7);
			Rezervacije.getInstance().potpunoAnulirajRezervaciju(ID);
			initTable();
			System.out.println("Edit JAKAAAAA pressed");
			
		});
		
		btnPotvrdi2.addActionListener(e -> {
			int row = table.getSelectedRow();
			if (row == -1) {
				JOptionPane.showMessageDialog(null, "Morate selektovati red u tabeli", "Greska",
						JOptionPane.WARNING_MESSAGE);
				return;
			}
			int ID = (int) table.getValueAt(row, 7);
			boolean uspjeh = Rezervacije.getInstance().promijeniStatus(ID, Status.POTVRDJENA);
			initTable();
			System.out.println("Edit JAKAAAAA pressed");
			
			if(!uspjeh) {
				JOptionPane.showMessageDialog(null, "Nije moguce potvrditi rezervaciju, nema dovoljno soba", "Greska",
						JOptionPane.WARNING_MESSAGE);
			}
			
		});
		
		btnOdbij.addActionListener(e -> {
			int row = table.getSelectedRow();
			if (row == -1) {
				JOptionPane.showMessageDialog(null, "Morate selektovati red u tabeli", "Greska",
						JOptionPane.WARNING_MESSAGE);
				return;
			}
			int ID = (int) table.getValueAt(row, 7);
			Rezervacije.getInstance().promijeniStatus(ID, Status.ODBIJENA);
			initTable();
			System.out.println("Edit JAKAAAAA pressed");
		});
		
		btnFiltriraj.addActionListener(e -> {
			RezervacijeFilter filter = new RezervacijeFilter(thisOne);
			filter.setVisible(true);
			
		});
		
		
	}
	
	public void filterTable(HashSet<Dusluge> usluge, HashSet<TipSobe> tipovi, int ID, int minCijena, int MaxCijena ) {
		Object[][] rezervacije = RezervacijaDostupnost.getInstance().vratiSveRezervacijeZaTabluFiltrirane(usluge, tipovi, ID, minCijena, MaxCijena);
		table.setModel(new javax.swing.table.DefaultTableModel(
				rezervacije,
				new String[] { "Korisnicko Ime", "Pocetak", "Kraj", "Tip Sobe", "Usluge", "Cijena", "Status", "ID",
						"ID Sobe" }) {
			@Override
			 public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 5) {
                    return Integer.class;
                }
                return super.getColumnClass(columnIndex);
            }
        
		});
		
		//sortuje po cijeni
		sorter = new TableRowSorter<TableModel>(table.getModel());
		
		DefaultTableCellRenderer leftRenderer = new DefaultTableCellRenderer();
        ((DefaultTableCellRenderer) leftRenderer).setHorizontalAlignment(JLabel.LEFT);
        table.getColumnModel().getColumn(5).setCellRenderer(leftRenderer);
		
		
		
		
		table.setRowSorter(sorter);
		
		sorter.setSortKeys(Arrays.asList(new RowSorter.SortKey(5, SortOrder.DESCENDING)));
		//sorter.setSortKeys(Arrays.asList(new RowSorter.SortKey(5, SortOrder.ASCENDING)));
	}
	
	
	
	
}

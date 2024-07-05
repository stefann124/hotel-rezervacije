package tables;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

import addWindows.CjenovnikDodaj;
import dostupnost.CjenovnikDostupnost;
import dostupnost.SobaDostupnost;
import entiteti.Cjenovnik;
import projekat.Cjenovnici;

public class TableCijenovnici extends MainTable {

	private JFrame parentFrame;
	private JFrame thisTable = this;
	
	public TableCijenovnici(JFrame parentFrame) {
        super(parentFrame);
        this.parentFrame = parentFrame;
        initTable();
        initButtons();
    }
	
	public void initTable() {
		table.setModel(new javax.swing.table.DefaultTableModel(
                CjenovnikDostupnost.getInstance().sviCjenovniciUObject(),
                new String[] { "Pocetak vazenja", "Kraj vazenja",  "ID", }));
	}
	
	public void initButtons() {
		btnNewButton.addActionListener(e -> {
            CjenovnikDodaj form = new CjenovnikDodaj(thisTable, -1);
            form.setVisible(true);
            initTable();
        });
        
        btnNewButton_1.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
            	JOptionPane.showMessageDialog(null, "Morate selektovati red u tabeli", "Greska", JOptionPane.WARNING_MESSAGE);
            	return;
            }
            CjenovnikDodaj form = new CjenovnikDodaj(thisTable, (int) table.getValueAt(row, 2));
            form.setVisible(true);
            initTable();
	});
        
        btnNewButton_2.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
            	JOptionPane.showMessageDialog(null, "Morate selektovati red u tabeli", "Greska", JOptionPane.WARNING_MESSAGE);
            	return;
            }
            int id = (int) table.getValueAt(row, 2);
            Cjenovnici.getInstance().removeCjenovnik(id);
            initTable();
        });
    }
	
}
	


package tables;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

import addWindows.SobaDodaj;
import dostupnost.RezervacijaDostupnost;
import dostupnost.SobaDostupnost;
import entiteti.Soba;
import projekat.Sobe;

public class TableSobe extends MainTable {
	
	private static final long serialVersionUID = 1L;
	private JFrame parentFrame;
	private TableSobe thisOne = this;
	
	public TableSobe(JFrame parentFrame) {
		super(parentFrame);
		this.parentFrame = parentFrame;
		
		
		
		
		
		initTable();
		initButtons();
	}

	public void initTable() {
		table.setModel(new javax.swing.table.DefaultTableModel(
                SobaDostupnost.getInstance().sveSobeZaTabelu(),
                new String[] { "Tip", "Zauzetost",  "ID", }));
	
	}
	
	private void initButtons() {
		btnNewButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                 SobaDodaj sobaDodaj = new SobaDodaj(thisOne, -1);
                 sobaDodaj.setVisible(true);
                 initTable();
            }
        });
        btnNewButton_1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
            	
				if (table.getSelectedRow() == -1) {
					//show error with Jpane
					JOptionPane.showMessageDialog(null, "Niste izabrali sobu za editovanje.", "Info", JOptionPane.INFORMATION_MESSAGE);
					return;
				}
            	
            	int id = (int) table.getValueAt(table.getSelectedRow(), 2);
            	SobaDodaj sobaDodaj = new SobaDodaj(thisOne, id );
                sobaDodaj.setVisible(true);
                initTable();
            }
        });
        btnNewButton_2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
            	if (table.getSelectedRow() == -1) {
					
					JOptionPane.showMessageDialog(null, "Niste izabrali sobu za editovanje.", "Info", JOptionPane.INFORMATION_MESSAGE);
					return;
				}
            	
				int id = (int) table.getValueAt(table.getSelectedRow(), 2);
				Soba soba = Sobe.getInstance().getByID(id);
				soba.pripremiZaUklananje();
				Sobe.getInstance().removeSoba(id);
				initTable();

				
            }
        });
    }
	
	
}

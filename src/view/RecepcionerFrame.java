package view;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import net.miginfocom.swing.MigLayout;
import projekat.Rezervacije;
import projekat.Sobe;

import javax.swing.AbstractButton;
import javax.swing.JButton;
import javax.swing.JTable;

import addWindows.RezervacijaDodaj;

import java.awt.FlowLayout;
import java.awt.GridBagLayout;
import javax.swing.JScrollPane;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import dostupnost.Dostupnost;
import dostupnost.SobaDostupnost;
import enumi.Status;
import enumi.Zauzetost;

public class RecepcionerFrame extends MainFrame {
	private static final long serialVersionUID = 1L;
	private JTable table;
	private JButton btnCheckIn;
	private GridBagLayout gridBagLayout;
	private JButton btnCheckOut;
	
	
	
	public RecepcionerFrame() {
	
		super();
		
		setTitle("Recepcioner Frame");
		
		
		 gridBagLayout = new GridBagLayout();
		gridBagLayout.columnWidths = new int[]{30, 0, 0, 0, 0, 0, 0, 0, 0, 0};
		gridBagLayout.rowHeights = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
		gridBagLayout.columnWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, Double.MIN_VALUE};
		gridBagLayout.rowWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, Double.MIN_VALUE};
		getContentPane().setLayout(gridBagLayout);
		
		 btnCheckIn = new JButton("Check-in");
		GridBagConstraints gbc_btnCheckIn = new GridBagConstraints();
		gbc_btnCheckIn.gridwidth = 2;
		gbc_btnCheckIn.insets = new Insets(0, 0, 5, 5);
		gbc_btnCheckIn.gridx = 1;
		gbc_btnCheckIn.gridy = 6;
		getContentPane().add(btnCheckIn, gbc_btnCheckIn);
		
		btnCheckOut = new JButton("Check-out");
		GridBagConstraints gbc_btnCheckOut = new GridBagConstraints();
		gbc_btnCheckOut.insets = new Insets(0, 0, 5, 5);
		gbc_btnCheckOut.gridx = 3;
		gbc_btnCheckOut.gridy = 6;
		getContentPane().add(btnCheckOut, gbc_btnCheckOut);
		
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
		initTable();
		
		
		for (int i = 0; i < gridBagLayout.columnWidths.length; i++) {
			gridBagLayout.columnWidths[i] = 30;
		}
		for (int i = 0; i < gridBagLayout.rowHeights.length; i++) {
			gridBagLayout.rowHeights[i] = 30;
		}
		
		table.setDefaultEditor(Object.class, null);
		
		
		
		
		
		
	}
	
	
	
	
	public void setbuttons() {
		AbstractButton button = null;
		
		
		btnCheckIn.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				int row = table.getSelectedRow();
				if (row == -1) {
					JOptionPane.showMessageDialog(null, "Niste izabrali red", "Error", JOptionPane.ERROR_MESSAGE);
					return;
				}
				
				int id = (int) table.getValueAt(row, 2);
				if (Sobe.getInstance().getStanje(id) != Zauzetost.SLOBODNA) {
					JOptionPane.showMessageDialog(null, "Soba nije slobodna!", "Error", JOptionPane.ERROR_MESSAGE);
					return;
				}else {
				Sobe.getInstance().setStanje(id, Zauzetost.ZAUZETO);
				initTable();
				}
				
			}
		 });

		btnCheckOut.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int row = table.getSelectedRow();
                if (row == -1) {
                    JOptionPane.showMessageDialog(null, "Niste izabrali red", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                int id = (int) table.getValueAt(row, 2);
                if(Sobe.getInstance().getStanje(id) != Zauzetost.ZAUZETO) {
                	JOptionPane.showMessageDialog(null, "Soba nije zauzeta, pa ne moze biti check-outa!!", "Error", JOptionPane.ERROR_MESSAGE);
                	return;
                }
                	else { Sobe.getInstance().setStanje(id, Zauzetost.SPREMANJE);}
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
                SobaDostupnost.getInstance().sveSobeZaTabelu(),
                new String[] { "Tip", "Zauzetost",  "ID", }));
	
	}
	
	public void refreshTable() {
		initTable();
	}
	
	
}

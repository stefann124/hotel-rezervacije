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
import enumi.Status;
import enumi.Zauzetost;

public class SobaricaFrame extends MainFrame {
	private static final long serialVersionUID = 1L;
	private JTable table;
	private JButton btnNewButton;
	private GridBagLayout gridBagLayout;
	
	public SobaricaFrame() {
	
		super();
		
		setTitle("Sobarica Frame");
		
		
		 gridBagLayout = new GridBagLayout();
		gridBagLayout.columnWidths = new int[]{30, 0, 0, 0, 0, 0, 0, 0, 0, 0};
		gridBagLayout.rowHeights = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
		gridBagLayout.columnWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, Double.MIN_VALUE};
		gridBagLayout.rowWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, Double.MIN_VALUE};
		getContentPane().setLayout(gridBagLayout);
		
		 btnNewButton = new JButton("Spremi");
		GridBagConstraints gbc_btnNewButton = new GridBagConstraints();
		gbc_btnNewButton.gridwidth = 2;
		gbc_btnNewButton.insets = new Insets(0, 0, 5, 5);
		gbc_btnNewButton.gridx = 1;
		gbc_btnNewButton.gridy = 6;
		getContentPane().add(btnNewButton, gbc_btnNewButton);
		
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
		
		table.setModel(
				new javax.swing.table.DefaultTableModel(
						Dostupnost.getInstance().vratiSobeSobariceZaTablu(),
						new String[] { "Tip", "Zauzetost" , "ID"}));
		
		setbuttons();
		
		
		for (int i = 0; i < gridBagLayout.columnWidths.length; i++) {
			gridBagLayout.columnWidths[i] = 30;
		}
		for (int i = 0; i < gridBagLayout.rowHeights.length; i++) {
			gridBagLayout.rowHeights[i] = 30;
		}
		
		
		table.setDefaultEditor(Object.class, null);
		
		
		
		
		
		
	}
	
	
	
	public void otkazi() {
		int row = table.getSelectedRow();
		int col = table.getSelectedColumn();
		table.setValueAt(55, row, col);
	}
	
	public void setbuttons() {
		AbstractButton button = null;
		
		
		btnNewButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				int row = table.getSelectedRow();
				if (row == -1) {
					JOptionPane.showMessageDialog(null, "Niste izabrali red", "Error", JOptionPane.ERROR_MESSAGE);
					return;
				}
				
				int id = (int) table.getValueAt(row, 2);
				Sobe.getInstance().setStanje(id, Zauzetost.SLOBODNA);
				updateTable();
				
			}

			

			
		});
		
    }
	private JFrame getFrame() {
		return this;
	}
	
	//ZA UPDAJTOVANJE TABLE
	public void updateTable() {
		table.setModel(new javax.swing.table.DefaultTableModel(Dostupnost.getInstance().vratiSobeSobariceZaTablu(),
				new String[] { "Tip", "Zauzetost", "ID" }));
	}
	
	@Override
	public void refreshTable() {
		updateTable();
	}
	
	
}

package view;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import net.miginfocom.swing.MigLayout;
import projekat.Rezervacije;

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
import javax.swing.JTextField;
import javax.swing.JLabel;

public class GuestFrame extends MainFrame {
	private static final long serialVersionUID = 1L;
	private JTable table;
	private JButton btnNewButton;
	private GridBagLayout gridBagLayout;
	private JButton btnOtkazi;
	private JTextField textField;
	private JLabel lblUkupnaCijena;
	
	
	public GuestFrame() {
	
		super();
		
		setTitle("Guest Frame");
		
		
		 gridBagLayout = new GridBagLayout();
		gridBagLayout.columnWidths = new int[]{30, 0, 0, 0, 0, 0, 100, 100, 0, 0, 0};
		gridBagLayout.rowHeights = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
		gridBagLayout.columnWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 1.0, 1.0, 1.0, Double.MIN_VALUE};
		gridBagLayout.rowWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, Double.MIN_VALUE};
		getContentPane().setLayout(gridBagLayout);
		
		 btnNewButton = new JButton("Dodaj rezervaciju");
		GridBagConstraints gbc_btnNewButton = new GridBagConstraints();
		gbc_btnNewButton.gridwidth = 2;
		gbc_btnNewButton.insets = new Insets(0, 0, 5, 5);
		gbc_btnNewButton.gridx = 1;
		gbc_btnNewButton.gridy = 6;
		getContentPane().add(btnNewButton, gbc_btnNewButton);
		
		btnOtkazi = new JButton("Otkazi");
		GridBagConstraints gbc_btnOtkazi = new GridBagConstraints();
		gbc_btnOtkazi.insets = new Insets(0, 0, 5, 5);
		gbc_btnOtkazi.gridx = 3;
		gbc_btnOtkazi.gridy = 6;
		getContentPane().add(btnOtkazi, gbc_btnOtkazi);
		
		lblUkupnaCijena = new JLabel("Ukupna cijena:");
		GridBagConstraints gbc_lblUkupnaCijena = new GridBagConstraints();
		gbc_lblUkupnaCijena.insets = new Insets(0, 0, 5, 5);
		gbc_lblUkupnaCijena.anchor = GridBagConstraints.EAST;
		gbc_lblUkupnaCijena.gridx = 5;
		gbc_lblUkupnaCijena.gridy = 6;
		getContentPane().add(lblUkupnaCijena, gbc_lblUkupnaCijena);
		
		textField = new JTextField();
		GridBagConstraints gbc_textField = new GridBagConstraints();
		gbc_textField.fill = GridBagConstraints.HORIZONTAL;
		gbc_textField.insets = new Insets(0, 0, 5, 5);
		gbc_textField.gridx = 6;
		gbc_textField.gridy = 6;
		getContentPane().add(textField, gbc_textField);
		textField.setColumns(10);
		
		JScrollPane scrollPane = new JScrollPane();
		GridBagConstraints gbc_scrollPane = new GridBagConstraints();
		gbc_scrollPane.gridheight = 10;
		gbc_scrollPane.gridwidth = 9;
		gbc_scrollPane.fill = GridBagConstraints.BOTH;
		gbc_scrollPane.gridx = 1;
		gbc_scrollPane.gridy = 7;
		getContentPane().add(scrollPane, gbc_scrollPane);
		
		table = new JTable();
		scrollPane.setViewportView(table);
		
		//table.setModel(
				//new javax.swing.table.DefaultTableModel(
						//Dostupnost.getInstance().vratiRezervacijeZaTablu(),
						//new String[] { "Pocetak", "Kraj", "Tip Sobe", "Usluge", "Cijena", "Status", "ID" }));
		
		updateTable();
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
				RezervacijaDodaj add = new RezervacijaDodaj(getFrame());
				add.setVisible(true);
			}

			
		});
		
		btnOtkazi.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
            	int row  = table.getSelectedRow();
            	
            	if(row != -1) {
            	
            	int col = 5;
            	table.setValueAt(Status.OTKAZANA, row, col);
            	
            	Rezervacije.getInstance().promijeniStatus( (int) table.getValueAt(row, 6), Status.OTKAZANA);
            	
            	} else {
            		
            		 JOptionPane.showMessageDialog(null, "Niste izabrali red", "Error", JOptionPane.ERROR_MESSAGE);
            	}
            	
            }
        });
		
		//make textfield uneditable
		textField.setEditable(false);
		
    }
	private JFrame getFrame() {
		return this;
	}
	
	//ZA UPDAJTOVANJE TABLE
	public void updateTable() {
		Object[][] rezervacije = Dostupnost.getInstance().vratiRezervacijeZaTablu();
		table.setModel(new javax.swing.table.DefaultTableModel(rezervacije,
				new String[] { "Pocetak", "Kraj", "Tip Sobe", "Usluge", "Cijena", "Status", "ID" }));
		
		this.textField.setText(Integer.toString(izracunajUkupnuCijenu(rezervacije)));
		
		
		
	}
	
	public void refreshTable() {
		updateTable();
	}
	
	public int izracunajUkupnuCijenu(Object[][] rezervacije) {
		int ukupnaCijena = 0;
		for (int i = 0; i < rezervacije.length; i++) {
			ukupnaCijena += (int) rezervacije[i][4];
		}
		return ukupnaCijena;
	}
	
	
}
	
	
	



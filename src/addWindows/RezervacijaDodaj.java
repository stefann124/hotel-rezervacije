package addWindows;

import javax.swing.JDialog;
import javax.swing.JFrame;

import entiteti.Rezervacija;
import enumi.Dusluge;
import enumi.OsobinaSobe;
import projekat.DodatneUsluge;
import projekat.Rezervacije;
import view.GuestFrame;

import java.awt.GridBagLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.util.ArrayList;
import java.util.HashSet;

import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JToggleButton;
import javax.swing.JButton;
import org.jdatepicker.impl.JDatePanelImpl;
import org.jdatepicker.impl.JDatePickerImpl;
import org.jdatepicker.impl.SqlDateModel;

import dostupnost.Dostupnost;
import dostupnost.SobaDostupnost;

import javax.swing.JTextField;
import javax.swing.JPanel;
import java.awt.GridLayout;
import javax.swing.JCheckBox;
import enumi.TipSobe;

public class RezervacijaDodaj extends JDialog {
	
	private static final long serialVersionUID = 5L;
	private Rezervacija rezervacija;
	private JFrame parent;
	private Rezervacija rezervacijaZaIzmenu = null;
	private JTextField textField;
	private JTextField textField_1;
	private String checked = "";
	private JButton btnOdaberi;
	private JButton btnOdustani;
	private JButton btnNapravi;
	private JButton btnOsobine;
	JComboBox comboBox;
	private HashSet<OsobinaSobe> osobine = new HashSet<OsobinaSobe>();
	
	
	
	public RezervacijaDodaj(JFrame parent) {
		super(parent, true);
		this.parent = parent;
		this.setTitle("Nova rezervacija");
		
		
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setLocationRelativeTo(null);
		setResizable(false);
		
		GridBagLayout gridBagLayout = new GridBagLayout();
		gridBagLayout.columnWidths = new int[]{0, 0, 0, 0, 0, 0, 0};
		gridBagLayout.rowHeights = new int[]{0, 29, 29, 29, 0, 29, 0, 0, 0, 0, 0, 0, 0, 0, 0};
		gridBagLayout.columnWeights = new double[]{0.0, 1.0, 0.0, 1.0, 1.0, 0.0, Double.MIN_VALUE};
		gridBagLayout.rowWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 1.0, 1.0, 0.0, 0.0, Double.MIN_VALUE};
		getContentPane().setLayout(gridBagLayout);
		
		JLabel lblNewLabel = new JLabel("Datum pocetka:");
		GridBagConstraints gbc_lblNewLabel = new GridBagConstraints();
		gbc_lblNewLabel.anchor = GridBagConstraints.WEST;
		gbc_lblNewLabel.insets = new Insets(0, 0, 5, 5);
		gbc_lblNewLabel.gridx = 1;
		gbc_lblNewLabel.gridy = 2;
		getContentPane().add(lblNewLabel, gbc_lblNewLabel);
		
		textField_1 = new JTextField();
		GridBagConstraints gbc_textField_1 = new GridBagConstraints();
		gbc_textField_1.gridwidth = 2;
		gbc_textField_1.insets = new Insets(0, 0, 5, 5);
		gbc_textField_1.fill = GridBagConstraints.BOTH;
		gbc_textField_1.gridx = 3;
		gbc_textField_1.gridy = 2;
		getContentPane().add(textField_1, gbc_textField_1);
		textField_1.setColumns(10);
		
		JLabel lblDatumKraja = new JLabel("Datum kraja:");
		GridBagConstraints gbc_lblDatumKraja = new GridBagConstraints();
		gbc_lblDatumKraja.insets = new Insets(0, 0, 5, 5);
		gbc_lblDatumKraja.anchor = GridBagConstraints.WEST;
		gbc_lblDatumKraja.gridx = 1;
		gbc_lblDatumKraja.gridy = 3;
		getContentPane().add(lblDatumKraja, gbc_lblDatumKraja);
		
		textField = new JTextField();
		GridBagConstraints gbc_textField = new GridBagConstraints();
		gbc_textField.gridwidth = 2;
		gbc_textField.insets = new Insets(0, 0, 5, 5);
		gbc_textField.fill = GridBagConstraints.BOTH;
		gbc_textField.gridx = 3;
		gbc_textField.gridy = 3;
		getContentPane().add(textField, gbc_textField);
		textField.setColumns(10);
		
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
		gbc_btnOdaberi.fill = GridBagConstraints.HORIZONTAL;
		gbc_btnOdaberi.insets = new Insets(0, 0, 5, 5);
		gbc_btnOdaberi.gridx = 3;
		gbc_btnOdaberi.gridy = 7;
		getContentPane().add(btnOdaberi, gbc_btnOdaberi);
		 
		  btnOsobine = new JButton("Osobine");
		 GridBagConstraints gbc_btnOsobine = new GridBagConstraints();
		 gbc_btnOsobine.insets = new Insets(0, 0, 5, 5);
		 gbc_btnOsobine.gridx = 4;
		 gbc_btnOsobine.gridy = 7;
		 getContentPane().add(btnOsobine, gbc_btnOsobine);
		
		
		 btnOdustani = new JButton("Odustani");
		GridBagConstraints gbc_btnOdustani = new GridBagConstraints();
		gbc_btnOdustani.fill = GridBagConstraints.HORIZONTAL;
		gbc_btnOdustani.insets = new Insets(0, 0, 5, 5);
		gbc_btnOdustani.gridx = 3;
		gbc_btnOdustani.gridy = 12;
		getContentPane().add(btnOdustani, gbc_btnOdustani);
		
		 btnNapravi = new JButton("Napravi");
		GridBagConstraints gbc_btnNapravi = new GridBagConstraints();
		gbc_btnNapravi.fill = GridBagConstraints.HORIZONTAL;
		gbc_btnNapravi.insets = new Insets(0, 0, 5, 5);
		gbc_btnNapravi.gridx = 4;
		gbc_btnNapravi.gridy = 12;
		getContentPane().add(btnNapravi, gbc_btnNapravi);
		
		
		initGUI();
		
		addDataPickers();
		
		
		pack();

	}


	private void initGUI() {
		
		btnOdaberi.addActionListener(e -> {
			addUslugePanel().setVisible(true);
			
		});
		btnOdustani.addActionListener(e -> {
			dispose();
		});
		
		btnNapravi.addActionListener(e -> {
			
			String pocetak = textField_1.getText();
			String kraj = textField.getText();
			TipSobe tipSobe =  (TipSobe) comboBox.getSelectedItem();
			
			Rezervacija rezervacija = Dostupnost.getInstance().vratiRezervacijeZaTablu(pocetak, kraj, tipSobe, checked);
			if (rezervacija != null) {
				Rezervacije.getInstance().addRezervacije(rezervacija);
				// update table
				((GuestFrame) this.parent).updateTable();
				
				
				dispose();
			} else {
				JOptionPane.showMessageDialog(null, "Molimo vas provjerite unos", "Error", JOptionPane.ERROR_MESSAGE);
				
			}
			
			
		});
		
		btnOsobine.addActionListener(e -> {
			RezervacijaDodajOsobine dodajOsobine = new RezervacijaDodajOsobine(this);
			dodajOsobine.setVisible(true);
		});
		
		
		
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
			});
			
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
	
	
	//ZA OSOBINE
	public void updateOsobine(HashSet<OsobinaSobe> osobine) {
		this.osobine = osobine;
		HashSet<TipSobe> tipovi = SobaDostupnost.getInstance().vratiTipoveSoba(osobine);
		if(osobine.isEmpty()) {
            comboBox.setModel(new DefaultComboBoxModel(TipSobe.values()));
            return;
		}
		
		if (tipovi.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nema soba sa odabranim osobinama", "Error", JOptionPane.ERROR_MESSAGE);
            comboBox.setModel(new DefaultComboBoxModel(TipSobe.values()));
        }else {
        	comboBox.setModel(new DefaultComboBoxModel(tipovi.toArray()));
        }
    
	}
	

}

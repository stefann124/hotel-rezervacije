package addWindows;

import javax.swing.JDialog;
import javax.swing.JFrame;
import java.awt.GridBagLayout;
import javax.swing.JCheckBox;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.util.ArrayList;
import java.util.HashSet;

import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;

import enumi.Dusluge;
import enumi.TipSobe;
import tables.TableRezervacije;

import javax.swing.JButton;

public class RezervacijeFilter extends JDialog {
	
	private static final long serialVersionUID = 1L;
	private JFrame parent;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	//define all the checkboxes here as privates also
	private JCheckBox chckbxDorucak;
	private JCheckBox chckbxJednokrevetna;
	private JCheckBox chckbxRucak;
	private JCheckBox chckbxDvokrevetna;
	private JCheckBox chckbxVecera;
	private JCheckBox chckbxDvokrevetna_1;
	private JCheckBox chckbxBazen;
	private JCheckBox chckbxTrokrevetna;
	private JCheckBox chckbxSpaCentar;
	private JCheckBox chckbxTrokrevetna_1;
	private JCheckBox chckbxBezUsluga;
	private JCheckBox chckbxTrokrevetna_2;
	//also the two buttons
	private JButton btnOtkazi;
	private JButton btnPotvrdi;
	private JDialog thisDialog = this;
	
	private HashSet<Dusluge> usluge = new HashSet<Dusluge>();
	private HashSet<TipSobe> TipoviSobe = new HashSet<TipSobe>();
	private int SobaID = -1;
	private int minCijena = 0;
	private int maxCijena = 0;

	public RezervacijeFilter(JFrame parent) {
		super(parent, "Filter rezervacija", true);
		
		this.parent = parent;
		setTitle("Filter rezervacija");
		setSize(800, 400);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		setModal(true);
		GridBagLayout gridBagLayout = new GridBagLayout();
		gridBagLayout.columnWidths = new int[]{0, 0, 0, 0, 0, 0, 0, 50, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
		gridBagLayout.rowHeights = new int[]{0, 0, 0, 0, 0, 0, 0, 0};
		gridBagLayout.columnWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE};
		gridBagLayout.rowWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE};
		getContentPane().setLayout(gridBagLayout);
		
		 chckbxDorucak = new JCheckBox("Dorucak");
		GridBagConstraints gbc_chckbxDorucak = new GridBagConstraints();
		gbc_chckbxDorucak.anchor = GridBagConstraints.WEST;
		gbc_chckbxDorucak.insets = new Insets(0, 0, 5, 5);
		gbc_chckbxDorucak.gridx = 1;
		gbc_chckbxDorucak.gridy = 1;
		getContentPane().add(chckbxDorucak, gbc_chckbxDorucak);
		
		JLabel lblIdSobe = new JLabel("ID sobe:");
		GridBagConstraints gbc_lblIdSobe = new GridBagConstraints();
		gbc_lblIdSobe.insets = new Insets(0, 0, 5, 5);
		gbc_lblIdSobe.anchor = GridBagConstraints.EAST;
		gbc_lblIdSobe.gridx = 6;
		gbc_lblIdSobe.gridy = 1;
		getContentPane().add(lblIdSobe, gbc_lblIdSobe);
		
		textField = new JTextField();
		GridBagConstraints gbc_textField = new GridBagConstraints();
		gbc_textField.gridwidth = 4;
		gbc_textField.insets = new Insets(0, 0, 5, 5);
		gbc_textField.fill = GridBagConstraints.BOTH;
		gbc_textField.gridx = 7;
		gbc_textField.gridy = 1;
		getContentPane().add(textField, gbc_textField);
		textField.setColumns(10);
		
		 chckbxJednokrevetna = new JCheckBox("Jednokrevetna(1)");
		GridBagConstraints gbc_chckbxJednokrevetna = new GridBagConstraints();
		gbc_chckbxJednokrevetna.anchor = GridBagConstraints.EAST;
		gbc_chckbxJednokrevetna.insets = new Insets(0, 0, 5, 5);
		gbc_chckbxJednokrevetna.gridx = 16;
		gbc_chckbxJednokrevetna.gridy = 1;
		chckbxJednokrevetna.setHorizontalTextPosition(SwingConstants.LEFT);
		
				getContentPane().add(chckbxJednokrevetna, gbc_chckbxJednokrevetna);
		
		 chckbxRucak = new JCheckBox("Rucak");
		GridBagConstraints gbc_chckbxRucak = new GridBagConstraints();
		gbc_chckbxRucak.anchor = GridBagConstraints.WEST;
		gbc_chckbxRucak.insets = new Insets(0, 0, 5, 5);
		gbc_chckbxRucak.gridx = 1;
		gbc_chckbxRucak.gridy = 2;
		getContentPane().add(chckbxRucak, gbc_chckbxRucak);
		
		JLabel lblMaxCijena = new JLabel("Max. cijena");
		GridBagConstraints gbc_lblMaxCijena = new GridBagConstraints();
		gbc_lblMaxCijena.insets = new Insets(0, 0, 5, 5);
		gbc_lblMaxCijena.anchor = GridBagConstraints.EAST;
		gbc_lblMaxCijena.gridx = 6;
		gbc_lblMaxCijena.gridy = 2;
		getContentPane().add(lblMaxCijena, gbc_lblMaxCijena);
		
		textField_1 = new JTextField();
		GridBagConstraints gbc_textField_1 = new GridBagConstraints();
		gbc_textField_1.gridwidth = 4;
		gbc_textField_1.insets = new Insets(0, 0, 5, 5);
		gbc_textField_1.fill = GridBagConstraints.BOTH;
		gbc_textField_1.gridx = 7;
		gbc_textField_1.gridy = 2;
		getContentPane().add(textField_1, gbc_textField_1);
		textField_1.setColumns(10);
		
		 chckbxDvokrevetna = new JCheckBox("Dvokrevetna(2)");
		GridBagConstraints gbc_chckbxDvokrevetna = new GridBagConstraints();
		gbc_chckbxDvokrevetna.anchor = GridBagConstraints.EAST;
		gbc_chckbxDvokrevetna.insets = new Insets(0, 0, 5, 5);
		gbc_chckbxDvokrevetna.gridx = 16;
		gbc_chckbxDvokrevetna.gridy = 2;
		chckbxDvokrevetna.setHorizontalTextPosition(SwingConstants.LEFT);
		getContentPane().add(chckbxDvokrevetna, gbc_chckbxDvokrevetna);
		
		 chckbxVecera = new JCheckBox("Vecera");
		GridBagConstraints gbc_chckbxVecera = new GridBagConstraints();
		gbc_chckbxVecera.anchor = GridBagConstraints.WEST;
		gbc_chckbxVecera.insets = new Insets(0, 0, 5, 5);
		gbc_chckbxVecera.gridx = 1;
		gbc_chckbxVecera.gridy = 3;
		getContentPane().add(chckbxVecera, gbc_chckbxVecera);
		
		JLabel lblMinCijena = new JLabel("Min. cijena");
		GridBagConstraints gbc_lblMinCijena = new GridBagConstraints();
		gbc_lblMinCijena.insets = new Insets(0, 0, 5, 5);
		gbc_lblMinCijena.anchor = GridBagConstraints.EAST;
		gbc_lblMinCijena.gridx = 6;
		gbc_lblMinCijena.gridy = 3;
		getContentPane().add(lblMinCijena, gbc_lblMinCijena);
		
		textField_2 = new JTextField();
		GridBagConstraints gbc_textField_2 = new GridBagConstraints();
		gbc_textField_2.gridwidth = 4;
		gbc_textField_2.insets = new Insets(0, 0, 5, 5);
		gbc_textField_2.fill = GridBagConstraints.BOTH;
		gbc_textField_2.gridx = 7;
		gbc_textField_2.gridy = 3;
		getContentPane().add(textField_2, gbc_textField_2);
		textField_2.setColumns(10);
		
		 chckbxDvokrevetna_1 = new JCheckBox("Dvokrevetna(1+1)");
		GridBagConstraints gbc_chckbxDvokrevetna_1 = new GridBagConstraints();
		gbc_chckbxDvokrevetna_1.anchor = GridBagConstraints.EAST;
		gbc_chckbxDvokrevetna_1.insets = new Insets(0, 0, 5, 5);
		gbc_chckbxDvokrevetna_1.gridx = 16;
		gbc_chckbxDvokrevetna_1.gridy = 3;
		chckbxDvokrevetna_1.setHorizontalTextPosition(SwingConstants.LEFT);
		getContentPane().add(chckbxDvokrevetna_1, gbc_chckbxDvokrevetna_1);
		
		 chckbxBazen = new JCheckBox("Bazen");
		GridBagConstraints gbc_chckbxBazen = new GridBagConstraints();
		gbc_chckbxBazen.anchor = GridBagConstraints.WEST;
		gbc_chckbxBazen.insets = new Insets(0, 0, 5, 5);
		gbc_chckbxBazen.gridx = 1;
		gbc_chckbxBazen.gridy = 4;
		getContentPane().add(chckbxBazen, gbc_chckbxBazen);
		
		 chckbxTrokrevetna = new JCheckBox("Trokrevetna(3)");
		GridBagConstraints gbc_chckbxTrokrevetna = new GridBagConstraints();
		gbc_chckbxTrokrevetna.anchor = GridBagConstraints.EAST;
		gbc_chckbxTrokrevetna.insets = new Insets(0, 0, 5, 5);
		gbc_chckbxTrokrevetna.gridx = 16;
		gbc_chckbxTrokrevetna.gridy = 4;
		chckbxTrokrevetna.setHorizontalTextPosition(SwingConstants.LEFT);
		getContentPane().add(chckbxTrokrevetna, gbc_chckbxTrokrevetna);
		
		 chckbxSpaCentar = new JCheckBox("Spa Centar");
		GridBagConstraints gbc_chckbxSpaCentar = new GridBagConstraints();
		gbc_chckbxSpaCentar.insets = new Insets(0, 0, 5, 5);
		gbc_chckbxSpaCentar.anchor = GridBagConstraints.WEST;
		gbc_chckbxSpaCentar.gridx = 1;
		gbc_chckbxSpaCentar.gridy = 5;
		getContentPane().add(chckbxSpaCentar, gbc_chckbxSpaCentar);
		
		 btnOtkazi = new JButton("Otkazi");
		GridBagConstraints gbc_btnOtkazi = new GridBagConstraints();
		gbc_btnOtkazi.insets = new Insets(0, 0, 5, 5);
		gbc_btnOtkazi.gridx = 6;
		gbc_btnOtkazi.gridy = 5;
		getContentPane().add(btnOtkazi, gbc_btnOtkazi);
		
		 btnPotvrdi = new JButton("Potvrdi");
		GridBagConstraints gbc_btnPotvrdi = new GridBagConstraints();
		gbc_btnPotvrdi.gridwidth = 3;
		gbc_btnPotvrdi.insets = new Insets(0, 0, 5, 5);
		gbc_btnPotvrdi.gridx = 8;
		gbc_btnPotvrdi.gridy = 5;
		getContentPane().add(btnPotvrdi, gbc_btnPotvrdi);
		
		 chckbxTrokrevetna_1 = new JCheckBox("Trokrevetna(2+1)");
		GridBagConstraints gbc_chckbxTrokrevetna_1 = new GridBagConstraints();
		gbc_chckbxTrokrevetna_1.anchor = GridBagConstraints.EAST;
		gbc_chckbxTrokrevetna_1.insets = new Insets(0, 0, 5, 5);
		gbc_chckbxTrokrevetna_1.gridx = 16;
		gbc_chckbxTrokrevetna_1.gridy = 5;
		chckbxTrokrevetna_1.setHorizontalTextPosition(SwingConstants.LEFT);
		getContentPane().add(chckbxTrokrevetna_1, gbc_chckbxTrokrevetna_1);
		
		 chckbxBezUsluga = new JCheckBox("Bez usluga");
		GridBagConstraints gbc_chckbxBezUsluga = new GridBagConstraints();
		gbc_chckbxBezUsluga.insets = new Insets(0, 0, 0, 5);
		gbc_chckbxBezUsluga.gridx = 1;
		gbc_chckbxBezUsluga.gridy = 6;
		getContentPane().add(chckbxBezUsluga, gbc_chckbxBezUsluga);
		
		 chckbxTrokrevetna_2 = new JCheckBox("Trokrevetna(1+1+1)");
		GridBagConstraints gbc_chckbxTrokrevetna_2 = new GridBagConstraints();
		gbc_chckbxTrokrevetna_2.anchor = GridBagConstraints.EAST;
		gbc_chckbxTrokrevetna_2.insets = new Insets(0, 0, 0, 5);
		gbc_chckbxTrokrevetna_2.gridx = 16;
		gbc_chckbxTrokrevetna_2.gridy = 6;
		chckbxTrokrevetna_2.setHorizontalTextPosition(SwingConstants.LEFT);
		getContentPane().add(chckbxTrokrevetna_2, gbc_chckbxTrokrevetna_2);
		//setVisible(true);
		initializeButtons();
	}
	
	
	public void initializeButtons() {
		
		btnOtkazi.addActionListener(e -> {
			this.dispose();
		});
		
		btnPotvrdi.addActionListener(e -> {
			
			if (checkAllFields()) {
				initializeAll();
				//sad to mora da se proslijedi nekoj funkciji za dalju obradu
				((TableRezervacije) this.parent).filterTable(this.usluge,this.TipoviSobe,this.SobaID,this.minCijena,this.maxCijena);
				this.dispose();
			}
		});
		
	}
	
	public void initializeTipoviSobe() {
		if(chckbxJednokrevetna.isSelected()) {
            TipoviSobe.add(TipSobe.JEDNOKREVETNA);
        }
        if(chckbxDvokrevetna.isSelected()) {
            TipoviSobe.add(TipSobe.DVOKREVETNA);
        }
        if(chckbxDvokrevetna_1.isSelected()) {
            TipoviSobe.add(TipSobe.DVOKREVETNA11);
        }
        if(chckbxTrokrevetna.isSelected()) {
            TipoviSobe.add(TipSobe.TROKREVETNA3);
        }
        if(chckbxTrokrevetna_1.isSelected()) {
            TipoviSobe.add(TipSobe.TROKREVETNA21);
        }
        if(chckbxTrokrevetna_2.isSelected()) {
            TipoviSobe.add(TipSobe.TROKREVETNA111);
        }
    }
	
	public void initializeUsluge() {
		
		this.usluge = new HashSet<Dusluge>();
		
		if(chckbxDorucak.isSelected()) {
            usluge.add(Dusluge.DORUCAK);
        }
        if(chckbxRucak.isSelected()) {
            usluge.add(Dusluge.RUCAK);
        }
        if(chckbxVecera.isSelected()) {
            usluge.add(Dusluge.VECERA);
        }
        if(chckbxBazen.isSelected()) {
            usluge.add(Dusluge.BAZEN);
        }
        if(chckbxSpaCentar.isSelected()) {
            usluge.add(Dusluge.SPA_CENTAR);
        }
        
		if (chckbxBezUsluga.isSelected()) {
			this.usluge = null;
		}
    
	}
	
	public void initializeID() {
		if (textField.getText().isEmpty()) {
			this.SobaID = -1;
		} else {
			this.SobaID = Integer.parseInt(textField.getText());
		}
	}
	
	
	public void initializeCijene() {
		if (textField_2.getText().isEmpty()) {
			this.minCijena = 0;
		} else {
			this.minCijena = Integer.parseInt(textField_2.getText());
		}

		if (textField_1.getText().isEmpty()) {
			this.maxCijena = 0;
		} else {
			this.maxCijena = Integer.parseInt(textField_1.getText());
		}
	}
	
	
	public void initializeAll() {
		initializeTipoviSobe();
        initializeUsluge();
        initializeID();
        initializeCijene();
    
	}
	
	//funkcije koje provjere da li su polja prazna, ako nisu onda moraju da budu brojevi, inace error message
	public boolean isNumber(String text) {
		if (text.isEmpty()) {
			return true;
		}
		
		try {
			Integer.parseInt(text);
			return true;
		} catch (NumberFormatException e) {
			return false;
		}
	}
	
	public boolean checkAllFields() {
		
		boolean hasMistake = false;
		
		if (!isNumber(textField.getText())) {
            hasMistake = true;
        }
        if (!isNumber(textField_1.getText())) {
        	hasMistake = true;
        }
        if (!isNumber(textField_2.getText())) {
            hasMistake = true;
        }
        
		if (hasMistake) {
			
			JOptionPane.showMessageDialog(thisDialog, "Polja za ID sobe i cijene moraju biti brojevi!");
			return false;
		} else {
			return true;
		}
    
	}
	

}

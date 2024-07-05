package addWindows;

import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

import enumi.Dusluge;
import projekat.DodatneUsluge;

import java.awt.GridBagLayout;
import javax.swing.JCheckBox;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import javax.swing.JButton;

public class DodatneUslugeDodaj extends JDialog {
	private JFrame parent;
	private JDialog thisDialog = this;
	private JCheckBox chckbxDorucak;
	private JCheckBox chckbxSpaCentar;
	private JCheckBox chckbxRucak;
	private JCheckBox chckbxBazen;
	private JCheckBox chckbxVecera;
	private JButton btnOdustani;
	private JButton btnPotvrdi;
	
	
	public DodatneUslugeDodaj(JFrame parent) {
		super(parent, "Dodatne usluge meni", true);
		this.parent = parent;
		setSize(400, 400);
		setLocationRelativeTo(null);
		setResizable(false);
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		GridBagLayout gridBagLayout = new GridBagLayout();
		gridBagLayout.columnWidths = new int[]{30, 30, 30, 0, 0, 0};
		gridBagLayout.rowHeights = new int[]{30, 30, 30, 0, 0, 0, 0, 0, 0, 0, 0};
		gridBagLayout.columnWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE};
		gridBagLayout.rowWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE};
		getContentPane().setLayout(gridBagLayout);
		
		 chckbxDorucak = new JCheckBox("Dorucak");
		GridBagConstraints gbc_chckbxDorucak = new GridBagConstraints();
		gbc_chckbxDorucak.anchor = GridBagConstraints.WEST;
		gbc_chckbxDorucak.insets = new Insets(0, 0, 5, 5);
		gbc_chckbxDorucak.gridx = 3;
		gbc_chckbxDorucak.gridy = 3;
		getContentPane().add(chckbxDorucak, gbc_chckbxDorucak);
		
		 chckbxSpaCentar = new JCheckBox("Spa centar");
		GridBagConstraints gbc_chckbxSpaCentar = new GridBagConstraints();
		gbc_chckbxSpaCentar.anchor = GridBagConstraints.WEST;
		gbc_chckbxSpaCentar.insets = new Insets(0, 0, 5, 0);
		gbc_chckbxSpaCentar.gridx = 4;
		gbc_chckbxSpaCentar.gridy = 4;
		getContentPane().add(chckbxSpaCentar, gbc_chckbxSpaCentar);
		
		 chckbxRucak = new JCheckBox("Rucak");
		GridBagConstraints gbc_chckbxRucak = new GridBagConstraints();
		gbc_chckbxRucak.anchor = GridBagConstraints.WEST;
		gbc_chckbxRucak.insets = new Insets(0, 0, 5, 5);
		gbc_chckbxRucak.gridx = 3;
		gbc_chckbxRucak.gridy = 5;
		getContentPane().add(chckbxRucak, gbc_chckbxRucak);
		
		 chckbxBazen = new JCheckBox("Bazen");
		GridBagConstraints gbc_chckbxBazen = new GridBagConstraints();
		gbc_chckbxBazen.anchor = GridBagConstraints.WEST;
		gbc_chckbxBazen.insets = new Insets(0, 0, 5, 0);
		gbc_chckbxBazen.gridx = 4;
		gbc_chckbxBazen.gridy = 6;
		getContentPane().add(chckbxBazen, gbc_chckbxBazen);
		
		 chckbxVecera = new JCheckBox("Vecera");
		GridBagConstraints gbc_chckbxVecera = new GridBagConstraints();
		gbc_chckbxVecera.anchor = GridBagConstraints.WEST;
		gbc_chckbxVecera.insets = new Insets(0, 0, 5, 5);
		gbc_chckbxVecera.gridx = 3;
		gbc_chckbxVecera.gridy = 7;
		getContentPane().add(chckbxVecera, gbc_chckbxVecera);
		
		 btnOdustani = new JButton("Odustani");
		GridBagConstraints gbc_btnOdustani = new GridBagConstraints();
		gbc_btnOdustani.insets = new Insets(0, 0, 0, 5);
		gbc_btnOdustani.gridx = 3;
		gbc_btnOdustani.gridy = 9;
		getContentPane().add(btnOdustani, gbc_btnOdustani);
		
		 btnPotvrdi = new JButton("Potvrdi");
		GridBagConstraints gbc_btnPotvrdi = new GridBagConstraints();
		gbc_btnPotvrdi.gridx = 4;
		gbc_btnPotvrdi.gridy = 9;
		getContentPane().add(btnPotvrdi, gbc_btnPotvrdi);
		
		setButtons();
		initCheckBoxes();
		
	}
	
	
	public void setButtons() {
		btnOdustani.addActionListener(e -> thisDialog.dispose());
		
		btnPotvrdi.addActionListener(e -> {
			
			DodatneUsluge dodatneUsluge = DodatneUsluge.getInstance();
			
			if (chckbxDorucak.isSelected()) {
				dodatneUsluge.dodajUslugu(Dusluge.DORUCAK);
			}else {
				dodatneUsluge.izbrisiUslugu(Dusluge.DORUCAK);
            }
			
			if (chckbxSpaCentar.isSelected()) {
                dodatneUsluge.dodajUslugu(Dusluge.SPA_CENTAR);}
			else {
				dodatneUsluge.izbrisiUslugu(Dusluge.SPA_CENTAR);
            }
			
			if (chckbxRucak.isSelected()) {
                dodatneUsluge.dodajUslugu(Dusluge.RUCAK);}
			else {
				dodatneUsluge.izbrisiUslugu(Dusluge.RUCAK);
            }
			
			if (chckbxVecera.isSelected()) {
                dodatneUsluge.dodajUslugu(Dusluge.VECERA);}
			else {
				dodatneUsluge.izbrisiUslugu(Dusluge.VECERA);
            }
			
			if (chckbxBazen.isSelected()) {
                dodatneUsluge.dodajUslugu(Dusluge.BAZEN);}
			else {
				dodatneUsluge.izbrisiUslugu(Dusluge.BAZEN);
            }
			
			
			JOptionPane.showMessageDialog(parent, "Uspjesno ste dodali usluge", "Uspjesno", JOptionPane.INFORMATION_MESSAGE);
			
			
			thisDialog.dispose();
		});
		
	}
	
	public void initCheckBoxes() {
		DodatneUsluge dodatneUsluge = DodatneUsluge.getInstance();
        
        if (dodatneUsluge.sadrziUslugu(Dusluge.DORUCAK)) {
            chckbxDorucak.setSelected(true);
        }
        if (dodatneUsluge.sadrziUslugu(Dusluge.SPA_CENTAR)) {
            chckbxSpaCentar.setSelected(true);
        }
        if (dodatneUsluge.sadrziUslugu(Dusluge.RUCAK)) {
            chckbxRucak.setSelected(true);
        }
        if (dodatneUsluge.sadrziUslugu(Dusluge.VECERA)) {
            chckbxVecera.setSelected(true);
        }
        if (dodatneUsluge.sadrziUslugu(Dusluge.BAZEN)) {
            chckbxBazen.setSelected(true);
        }
    }
}
	


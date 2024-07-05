package addWindows;

import javax.swing.JDialog;
import javax.swing.JFrame;
import java.awt.GridBagLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.GridBagConstraints;
import java.awt.Insets;
import javax.swing.JTextField;

import dostupnost.CjenovnikDostupnost;
import entiteti.Cjenovnik;
import entiteti.ElementCjenovnika;
import enumi.Dusluge;
import enumi.TipSobe;
import projekat.Cjenovnici;

import javax.swing.JSplitPane;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.util.LinkedHashMap;
import java.awt.event.ActionEvent;

public class CjenovnikDodaj extends JDialog {

	private static final long serialVersionUID = 1L;
	private JFrame parent;
	private JDialog thisDialog = this;
	private int ID = -1;
	private JTextField jednokrevetna;
	private JTextField dvokrevetna;
	private JTextField dvokrevetna11;
	private JTextField trokrevetna3;
	private JTextField trokrevetna21;
	private JTextField trokrevetna111;
	private JTextField dorucak;
	private JTextField rucak;
	private JTextField vecera;
	private JTextField bazen;
	private JTextField spa;
	private JSplitPane splitPane;
	private JButton btnOdustani;
	private JButton btnPotvrdi;
	private JLabel lblpraznoZnaciOdsustvo;
	private JLabel lblVaziOd;
	private JLabel lblVaziDo;
	private JTextField pocetakDatum;
	private JTextField krajDatum;
	
	public CjenovnikDodaj(JFrame parent, int ID) {
		super(parent, "Dodaj cjenovnik", true);
		this.ID = ID;
		if (ID != -1) {
			setTitle("Izmijeni cjenovnik");
		}
		
		this.parent = parent;
		setSize(500,550);
		setLocationRelativeTo(null);
		setResizable(false);
		setDefaultCloseOperation(this.DISPOSE_ON_CLOSE);
		GridBagLayout gridBagLayout = new GridBagLayout();
		gridBagLayout.columnWidths = new int[]{0, 0, 0, 0, 0, 0, 0, 0};
		gridBagLayout.rowHeights = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 30, 30, 0, 0};
		gridBagLayout.columnWeights = new double[]{0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 1.0, Double.MIN_VALUE};
		gridBagLayout.rowWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE};
		getContentPane().setLayout(gridBagLayout);
		
		lblVaziOd = new JLabel("Vazi od:");
		GridBagConstraints gbc_lblVaziOd = new GridBagConstraints();
		gbc_lblVaziOd.insets = new Insets(0, 0, 5, 5);
		gbc_lblVaziOd.gridx = 1;
		gbc_lblVaziOd.gridy = 1;
		getContentPane().add(lblVaziOd, gbc_lblVaziOd);
		
		pocetakDatum = new JTextField();
		GridBagConstraints gbc_pocetakDatum = new GridBagConstraints();
		gbc_pocetakDatum.insets = new Insets(0, 0, 5, 5);
		gbc_pocetakDatum.fill = GridBagConstraints.HORIZONTAL;
		gbc_pocetakDatum.gridx = 4;
		gbc_pocetakDatum.gridy = 1;
		getContentPane().add(pocetakDatum, gbc_pocetakDatum);
		pocetakDatum.setColumns(10);
		
		lblVaziDo = new JLabel("Vazi do:");
		GridBagConstraints gbc_lblVaziDo = new GridBagConstraints();
		gbc_lblVaziDo.insets = new Insets(0, 0, 5, 5);
		gbc_lblVaziDo.gridx = 1;
		gbc_lblVaziDo.gridy = 2;
		getContentPane().add(lblVaziDo, gbc_lblVaziDo);
		
		krajDatum = new JTextField();
		GridBagConstraints gbc_krajDatum = new GridBagConstraints();
		gbc_krajDatum.insets = new Insets(0, 0, 5, 5);
		gbc_krajDatum.fill = GridBagConstraints.HORIZONTAL;
		gbc_krajDatum.gridx = 4;
		gbc_krajDatum.gridy = 2;
		getContentPane().add(krajDatum, gbc_krajDatum);
		krajDatum.setColumns(10);
		
		JLabel lblJednokrevetna = new JLabel("Jednokrevetna:");
		GridBagConstraints gbc_lblJednokrevetna = new GridBagConstraints();
		gbc_lblJednokrevetna.insets = new Insets(0, 0, 5, 5);
		gbc_lblJednokrevetna.gridx = 1;
		gbc_lblJednokrevetna.gridy = 3;
		getContentPane().add(lblJednokrevetna, gbc_lblJednokrevetna);
		
		jednokrevetna = new JTextField();
		GridBagConstraints gbc_jednokrevetna = new GridBagConstraints();
		gbc_jednokrevetna.insets = new Insets(0, 0, 5, 5);
		gbc_jednokrevetna.fill = GridBagConstraints.HORIZONTAL;
		gbc_jednokrevetna.gridx = 4;
		gbc_jednokrevetna.gridy = 3;
		getContentPane().add(jednokrevetna, gbc_jednokrevetna);
		jednokrevetna.setColumns(10);
		
		JLabel lblDvokrevetna = new JLabel("Dvokrevetna:");
		GridBagConstraints gbc_lblDvokrevetna = new GridBagConstraints();
		gbc_lblDvokrevetna.insets = new Insets(0, 0, 5, 5);
		gbc_lblDvokrevetna.gridx = 1;
		gbc_lblDvokrevetna.gridy = 4;
		getContentPane().add(lblDvokrevetna, gbc_lblDvokrevetna);
		
		dvokrevetna = new JTextField();
		GridBagConstraints gbc_dvokrevetna = new GridBagConstraints();
		gbc_dvokrevetna.insets = new Insets(0, 0, 5, 5);
		gbc_dvokrevetna.fill = GridBagConstraints.HORIZONTAL;
		gbc_dvokrevetna.gridx = 4;
		gbc_dvokrevetna.gridy = 4;
		getContentPane().add(dvokrevetna, gbc_dvokrevetna);
		dvokrevetna.setColumns(10);
		
		JLabel lblDvokrevetna_1 = new JLabel("Dvokrevetna(1+1):");
		GridBagConstraints gbc_lblDvokrevetna_1 = new GridBagConstraints();
		gbc_lblDvokrevetna_1.insets = new Insets(0, 0, 5, 5);
		gbc_lblDvokrevetna_1.gridx = 1;
		gbc_lblDvokrevetna_1.gridy = 5;
		getContentPane().add(lblDvokrevetna_1, gbc_lblDvokrevetna_1);
		
		dvokrevetna11 = new JTextField();
		GridBagConstraints gbc_dvokrevetna11 = new GridBagConstraints();
		gbc_dvokrevetna11.insets = new Insets(0, 0, 5, 5);
		gbc_dvokrevetna11.fill = GridBagConstraints.HORIZONTAL;
		gbc_dvokrevetna11.gridx = 4;
		gbc_dvokrevetna11.gridy = 5;
		getContentPane().add(dvokrevetna11, gbc_dvokrevetna11);
		dvokrevetna11.setColumns(10);
		
		JLabel lblTrokrevetna = new JLabel("Trokrevetna:");
		GridBagConstraints gbc_lblTrokrevetna = new GridBagConstraints();
		gbc_lblTrokrevetna.insets = new Insets(0, 0, 5, 5);
		gbc_lblTrokrevetna.gridx = 1;
		gbc_lblTrokrevetna.gridy = 6;
		getContentPane().add(lblTrokrevetna, gbc_lblTrokrevetna);
		
		trokrevetna3 = new JTextField();
		GridBagConstraints gbc_trokrevetna3 = new GridBagConstraints();
		gbc_trokrevetna3.insets = new Insets(0, 0, 5, 5);
		gbc_trokrevetna3.fill = GridBagConstraints.HORIZONTAL;
		gbc_trokrevetna3.gridx = 4;
		gbc_trokrevetna3.gridy = 6;
		getContentPane().add(trokrevetna3, gbc_trokrevetna3);
		trokrevetna3.setColumns(10);
		
		JLabel lblTrokrevetna_1 = new JLabel("Trokrevetna(2+1):");
		GridBagConstraints gbc_lblTrokrevetna_1 = new GridBagConstraints();
		gbc_lblTrokrevetna_1.insets = new Insets(0, 0, 5, 5);
		gbc_lblTrokrevetna_1.gridx = 1;
		gbc_lblTrokrevetna_1.gridy = 7;
		getContentPane().add(lblTrokrevetna_1, gbc_lblTrokrevetna_1);
		
		trokrevetna21 = new JTextField();
		GridBagConstraints gbc_trokrevetna21 = new GridBagConstraints();
		gbc_trokrevetna21.insets = new Insets(0, 0, 5, 5);
		gbc_trokrevetna21.fill = GridBagConstraints.HORIZONTAL;
		gbc_trokrevetna21.gridx = 4;
		gbc_trokrevetna21.gridy = 7;
		getContentPane().add(trokrevetna21, gbc_trokrevetna21);
		trokrevetna21.setColumns(10);
		
		JLabel lblTrokrevetna_2 = new JLabel("Trokrevetna(1+1+1):");
		GridBagConstraints gbc_lblTrokrevetna_2 = new GridBagConstraints();
		gbc_lblTrokrevetna_2.insets = new Insets(0, 0, 5, 5);
		gbc_lblTrokrevetna_2.gridx = 1;
		gbc_lblTrokrevetna_2.gridy = 8;
		getContentPane().add(lblTrokrevetna_2, gbc_lblTrokrevetna_2);
		
		trokrevetna111 = new JTextField();
		GridBagConstraints gbc_trokrevetna111 = new GridBagConstraints();
		gbc_trokrevetna111.insets = new Insets(0, 0, 5, 5);
		gbc_trokrevetna111.fill = GridBagConstraints.HORIZONTAL;
		gbc_trokrevetna111.gridx = 4;
		gbc_trokrevetna111.gridy = 8;
		getContentPane().add(trokrevetna111, gbc_trokrevetna111);
		trokrevetna111.setColumns(10);
		
		JLabel lblDorucak = new JLabel("Dorucak:");
		GridBagConstraints gbc_lblDorucak = new GridBagConstraints();
		gbc_lblDorucak.insets = new Insets(0, 0, 5, 5);
		gbc_lblDorucak.gridx = 1;
		gbc_lblDorucak.gridy = 9;
		getContentPane().add(lblDorucak, gbc_lblDorucak);
		
		dorucak = new JTextField();
		GridBagConstraints gbc_dorucak = new GridBagConstraints();
		gbc_dorucak.insets = new Insets(0, 0, 5, 5);
		gbc_dorucak.fill = GridBagConstraints.HORIZONTAL;
		gbc_dorucak.gridx = 4;
		gbc_dorucak.gridy = 9;
		getContentPane().add(dorucak, gbc_dorucak);
		dorucak.setColumns(10);
		
		JLabel lblRucak = new JLabel("Rucak:");
		GridBagConstraints gbc_lblRucak = new GridBagConstraints();
		gbc_lblRucak.insets = new Insets(0, 0, 5, 5);
		gbc_lblRucak.gridx = 1;
		gbc_lblRucak.gridy = 10;
		getContentPane().add(lblRucak, gbc_lblRucak);
		
		rucak = new JTextField();
		GridBagConstraints gbc_rucak = new GridBagConstraints();
		gbc_rucak.insets = new Insets(0, 0, 5, 5);
		gbc_rucak.fill = GridBagConstraints.HORIZONTAL;
		gbc_rucak.gridx = 4;
		gbc_rucak.gridy = 10;
		getContentPane().add(rucak, gbc_rucak);
		rucak.setColumns(10);
		
		JLabel lblVecera = new JLabel("Vecera:");
		GridBagConstraints gbc_lblVecera = new GridBagConstraints();
		gbc_lblVecera.insets = new Insets(0, 0, 5, 5);
		gbc_lblVecera.gridx = 1;
		gbc_lblVecera.gridy = 11;
		getContentPane().add(lblVecera, gbc_lblVecera);
		
		vecera = new JTextField();
		GridBagConstraints gbc_vecera = new GridBagConstraints();
		gbc_vecera.insets = new Insets(0, 0, 5, 5);
		gbc_vecera.fill = GridBagConstraints.HORIZONTAL;
		gbc_vecera.gridx = 4;
		gbc_vecera.gridy = 11;
		getContentPane().add(vecera, gbc_vecera);
		vecera.setColumns(10);
		
		JLabel lblBazen = new JLabel("Bazen:");
		GridBagConstraints gbc_lblBazen = new GridBagConstraints();
		gbc_lblBazen.insets = new Insets(0, 0, 5, 5);
		gbc_lblBazen.gridx = 1;
		gbc_lblBazen.gridy = 12;
		getContentPane().add(lblBazen, gbc_lblBazen);
		
		bazen = new JTextField();
		GridBagConstraints gbc_bazen = new GridBagConstraints();
		gbc_bazen.insets = new Insets(0, 0, 5, 5);
		gbc_bazen.fill = GridBagConstraints.HORIZONTAL;
		gbc_bazen.gridx = 4;
		gbc_bazen.gridy = 12;
		getContentPane().add(bazen, gbc_bazen);
		bazen.setColumns(10);
		
		JLabel lblSpaCentar = new JLabel("Spa centar:");
		GridBagConstraints gbc_lblSpaCentar = new GridBagConstraints();
		gbc_lblSpaCentar.insets = new Insets(0, 0, 5, 5);
		gbc_lblSpaCentar.gridx = 1;
		gbc_lblSpaCentar.gridy = 13;
		getContentPane().add(lblSpaCentar, gbc_lblSpaCentar);
		
		spa = new JTextField();
		GridBagConstraints gbc_spa = new GridBagConstraints();
		gbc_spa.insets = new Insets(0, 0, 5, 5);
		gbc_spa.fill = GridBagConstraints.HORIZONTAL;
		gbc_spa.gridx = 4;
		gbc_spa.gridy = 13;
		getContentPane().add(spa, gbc_spa);
		spa.setColumns(10);
		
		lblpraznoZnaciOdsustvo = new JLabel("(prazno znaci odsustvo)");
		GridBagConstraints gbc_lblpraznoZnaciOdsustvo = new GridBagConstraints();
		gbc_lblpraznoZnaciOdsustvo.insets = new Insets(0, 0, 5, 5);
		gbc_lblpraznoZnaciOdsustvo.gridx = 4;
		gbc_lblpraznoZnaciOdsustvo.gridy = 14;
		getContentPane().add(lblpraznoZnaciOdsustvo, gbc_lblpraznoZnaciOdsustvo);
		
		splitPane = new JSplitPane();
		GridBagConstraints gbc_splitPane = new GridBagConstraints();
		gbc_splitPane.insets = new Insets(0, 0, 5, 5);
		gbc_splitPane.fill = GridBagConstraints.BOTH;
		gbc_splitPane.gridx = 4;
		gbc_splitPane.gridy = 17;
		getContentPane().add(splitPane, gbc_splitPane);
		
		btnOdustani = new JButton("Odustani");
		btnOdustani.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		splitPane.setLeftComponent(btnOdustani);
		
		btnPotvrdi = new JButton("Potvrdi");
		splitPane.setRightComponent(btnPotvrdi);
		
		setButtons();
		setFields();
		
	}
	
	public void setButtons() {
		btnOdustani.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				thisDialog.dispose();
			}
		});
		
		btnPotvrdi.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                
            boolean uspjeh = true;
            
            if(ID == -1) {
            	uspjeh = CjenovnikDostupnost.getInstance().napraviCjenovnik(pocetakDatum.getText(),krajDatum.getText(), 
            			jednokrevetna.getText(), dvokrevetna.getText(), 
            			dvokrevetna11.getText(), trokrevetna3.getText(), trokrevetna21.getText(), trokrevetna111.getText(), 
            			dorucak.getText(), rucak.getText(), vecera.getText(), bazen.getText(), spa.getText());
            }
            else {
					uspjeh = CjenovnikDostupnost.getInstance().editujCjenovnik(ID, pocetakDatum.getText(),
							krajDatum.getText(), jednokrevetna.getText(), dvokrevetna.getText(),
							dvokrevetna11.getText(), trokrevetna3.getText(), trokrevetna21.getText(),
							trokrevetna111.getText(), dorucak.getText(), rucak.getText(), vecera.getText(),
							bazen.getText(), spa.getText());
            }
            
            if(uspjeh == false) {
            	
            	JOptionPane.showMessageDialog(null, "Molimo vas provjerite unos", "Error", JOptionPane.ERROR_MESSAGE);
            	
            } else {
            	dispose();
            }
            
	}
		});
	}
	
	public void setFields() {
		if (ID != -1) {
            Cjenovnik cjenovnik = Cjenovnici.getInstance().findByID(ID);
            
            pocetakDatum.setText(cjenovnik.getDatePocetak().toString());
            krajDatum.setText(cjenovnik.getDateKraj().toString());
            
            LinkedHashMap<ElementCjenovnika, Integer> cjenovnikMap = cjenovnik.getCijene();
            
			if (cjenovnik.contains(TipSobe.JEDNOKREVETNA)) {
				jednokrevetna.setText(Integer.toString(cjenovnik.getPriceUniversal(TipSobe.JEDNOKREVETNA)));
			}
			if (cjenovnik.contains(TipSobe.DVOKREVETNA)) {
				dvokrevetna.setText(Integer.toString(cjenovnik.getPriceUniversal(TipSobe.DVOKREVETNA)));
			}
			if (cjenovnik.contains(TipSobe.DVOKREVETNA11)) {
				dvokrevetna11.setText(Integer.toString(cjenovnik.getPriceUniversal(TipSobe.DVOKREVETNA11)));
			}
			
			if (cjenovnik.contains(TipSobe.TROKREVETNA3)) {
				trokrevetna3.setText(Integer.toString(cjenovnik.getPriceUniversal(TipSobe.TROKREVETNA3)));
				
			}
			
			if (cjenovnik.contains(TipSobe.TROKREVETNA21)) {
				trokrevetna21.setText(Integer.toString(cjenovnik.getPriceUniversal(TipSobe.TROKREVETNA21)));
            }
			
			if (cjenovnik.contains(TipSobe.TROKREVETNA111)) {
                trokrevetna111.setText(Integer.toString(cjenovnik.getPriceUniversal(TipSobe.TROKREVETNA111)));
            }
			
			if (cjenovnik.contains(Dusluge.DORUCAK)) {
			
				dorucak.setText(Integer.toString(cjenovnik.getPriceUniversal(Dusluge.DORUCAK)));
			
			}
			
			if (cjenovnik.contains(Dusluge.RUCAK)) {
				rucak.setText(Integer.toString(cjenovnik.getPriceUniversal(Dusluge.RUCAK)));
            }
			
			if (cjenovnik.contains(Dusluge.VECERA)) {
                vecera.setText(Integer.toString(cjenovnik.getPriceUniversal(Dusluge.VECERA)));
            }
			
			if (cjenovnik.contains(Dusluge.BAZEN)) {
                bazen.setText(Integer.toString(cjenovnik.getPriceUniversal(Dusluge.BAZEN)));
            }
			
			if (cjenovnik.contains(Dusluge.SPA_CENTAR)) {
                spa.setText(Integer.toString(cjenovnik.getPriceUniversal(Dusluge.SPA_CENTAR)));
            }
			
		}
    
	}
	
	
}

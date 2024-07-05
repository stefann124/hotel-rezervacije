package addWindows;

import javax.swing.JDialog;
import javax.swing.JFrame;

import entiteti.Soba;
import net.miginfocom.swing.MigLayout;
import projekat.Sobe;

import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.DefaultComboBoxModel;
import enumi.TipSobe;
import enumi.Zauzetost;

public class SobaDodaj extends JDialog {

	private static final long serialVersionUID = 1L;
	private JFrame parent;
	JComboBox tip;
	JComboBox zauzetost;
	JButton btnOtkazi;
	JButton btnPotvrdi;
	int ID  = -1;
	
	public SobaDodaj(JFrame parent, int ID) {
		super(parent, "Dodaj sobu", true);
		this.parent = parent;
		if(ID != -1) {
			setTitle("Izmjeni sobu");
		}
		
		this.ID = ID;
		
		setLocationRelativeTo(null);
		getContentPane().setLayout(new MigLayout("", "[][][][grow][][][22.00]", "[][][][][][][][][][][]"));
		
		 tip = new JComboBox();
		tip.setModel(new DefaultComboBoxModel(TipSobe.values()));
		getContentPane().add(tip, "cell 3 2 2 1,growx");
		
		 zauzetost = new JComboBox();
		zauzetost.setModel(new DefaultComboBoxModel(Zauzetost.values()));
		getContentPane().add(zauzetost, "cell 3 4 2 1,growx");
		
		 btnOtkazi = new JButton("Otkazi");
		getContentPane().add(btnOtkazi, "cell 4 9");
		
		 btnPotvrdi = new JButton("Potvrdi");
		getContentPane().add(btnPotvrdi, "cell 5 9");
		//set size of the dialog
		pack();
		setButtons();
		initValues();
	}
	
	private void setButtons() {
		btnOtkazi.addActionListener(e -> {
			dispose();
		});
		
		btnPotvrdi.addActionListener(e -> {
			if (this.ID == -1) {
				Sobe.getInstance().DodajSobu((TipSobe) tip.getSelectedItem(), (Zauzetost) zauzetost.getSelectedItem());
			} else {
				Soba soba = Sobe.getInstance().getByID(ID);
				soba.setVrsta((TipSobe) tip.getSelectedItem());
				soba.setStanje((Zauzetost) zauzetost.getSelectedItem());
			}
			dispose();
		});
		
	}
	
	private void initValues() {
		if(this.ID != -1) {
			
			Soba soba = Sobe.getInstance().getByID(ID);
			this.tip.setSelectedItem(soba.getVrsta());
			this.zauzetost.setSelectedItem(soba.getStanje());
			
		}
	}
	
}

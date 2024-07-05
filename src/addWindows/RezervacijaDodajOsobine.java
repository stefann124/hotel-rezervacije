package addWindows;

import java.util.HashSet;

import javax.swing.JDialog;
import javax.swing.JPanel;

import enumi.OsobinaSobe;
import java.awt.GridBagLayout;
import javax.swing.JCheckBox;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import javax.swing.JButton;

public class RezervacijaDodajOsobine extends JDialog {
	
	private static final long serialVersionUID = 1L;

	private HashSet<OsobinaSobe> osobine = new HashSet<OsobinaSobe>();
	private JDialog parent;
	private JDialog thisPanel = this;
	private JCheckBox chckbxTv;
	private JCheckBox chckbxKlimaUredjaj;
	private JCheckBox chckbxBalkon;
	private JCheckBox chckbxPusackaSoba;
	private JCheckBox chckbxNepusackaSoba;
	private JButton btnPotvrdi;
	private JButton btnNewButton;
	
	
	
	
	public RezervacijaDodajOsobine(JDialog parent) {
		super(parent, true);
		this.parent = parent;
		this.setTitle("Dodaj osobine");
		this.setSize(300, 300);
		this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		this.setLocationRelativeTo(null);
		this.setResizable(false);
		GridBagLayout gridBagLayout = new GridBagLayout();
		gridBagLayout.columnWidths = new int[]{22, 0, 0, 0, 0, 0, 0};
		gridBagLayout.rowHeights = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0};
		gridBagLayout.columnWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE};
		gridBagLayout.rowWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE};
		getContentPane().setLayout(gridBagLayout);
		
		 chckbxTv = new JCheckBox("TV");
		GridBagConstraints gbc_chckbxTv = new GridBagConstraints();
		gbc_chckbxTv.anchor = GridBagConstraints.WEST;
		gbc_chckbxTv.insets = new Insets(0, 0, 5, 5);
		gbc_chckbxTv.gridx = 2;
		gbc_chckbxTv.gridy = 1;
		getContentPane().add(chckbxTv, gbc_chckbxTv);
		
		 chckbxKlimaUredjaj = new JCheckBox("Klima uredjaj");
		GridBagConstraints gbc_chckbxKlimaUredjaj = new GridBagConstraints();
		gbc_chckbxKlimaUredjaj.anchor = GridBagConstraints.WEST;
		gbc_chckbxKlimaUredjaj.insets = new Insets(0, 0, 5, 5);
		gbc_chckbxKlimaUredjaj.gridx = 2;
		gbc_chckbxKlimaUredjaj.gridy = 2;
		getContentPane().add(chckbxKlimaUredjaj, gbc_chckbxKlimaUredjaj);
		
		 chckbxBalkon = new JCheckBox("Balkon");
		GridBagConstraints gbc_chckbxBalkon = new GridBagConstraints();
		gbc_chckbxBalkon.anchor = GridBagConstraints.WEST;
		gbc_chckbxBalkon.insets = new Insets(0, 0, 5, 5);
		gbc_chckbxBalkon.gridx = 2;
		gbc_chckbxBalkon.gridy = 3;
		getContentPane().add(chckbxBalkon, gbc_chckbxBalkon);
		
		 chckbxPusackaSoba = new JCheckBox("Pusacka soba");
		GridBagConstraints gbc_chckbxPusackaSoba = new GridBagConstraints();
		gbc_chckbxPusackaSoba.anchor = GridBagConstraints.WEST;
		gbc_chckbxPusackaSoba.insets = new Insets(0, 0, 5, 5);
		gbc_chckbxPusackaSoba.gridx = 2;
		gbc_chckbxPusackaSoba.gridy = 4;
		getContentPane().add(chckbxPusackaSoba, gbc_chckbxPusackaSoba);
		
		 chckbxNepusackaSoba = new JCheckBox("Nepusacka Soba");
		GridBagConstraints gbc_chckbxNepusackaSoba = new GridBagConstraints();
		gbc_chckbxNepusackaSoba.insets = new Insets(0, 0, 5, 5);
		gbc_chckbxNepusackaSoba.anchor = GridBagConstraints.WEST;
		gbc_chckbxNepusackaSoba.gridx = 2;
		gbc_chckbxNepusackaSoba.gridy = 5;
		getContentPane().add(chckbxNepusackaSoba, gbc_chckbxNepusackaSoba);
		
		 btnPotvrdi = new JButton("Potvrdi");
		GridBagConstraints gbc_btnPotvrdi = new GridBagConstraints();
		gbc_btnPotvrdi.fill = GridBagConstraints.HORIZONTAL;
		gbc_btnPotvrdi.insets = new Insets(0, 0, 0, 5);
		gbc_btnPotvrdi.gridx = 2;
		gbc_btnPotvrdi.gridy = 7;
		getContentPane().add(btnPotvrdi, gbc_btnPotvrdi);
		
		 btnNewButton = new JButton("Odustani");
		GridBagConstraints gbc_btnNewButton = new GridBagConstraints();
		gbc_btnNewButton.insets = new Insets(0, 0, 0, 5);
		gbc_btnNewButton.gridx = 3;
		gbc_btnNewButton.gridy = 7;
		getContentPane().add(btnNewButton, gbc_btnNewButton);
		
		initButtons();
		
		
	}
	
	public void initButtons() {
		btnPotvrdi.addActionListener(e -> {
			initializeOsobine();
			((RezervacijaDodaj) parent).updateOsobine(osobine);
			thisPanel.dispose();
		});
		btnNewButton.addActionListener(e -> {
			thisPanel.dispose();
		});
	}
	
	public void initializeOsobine() {
		if (chckbxTv.isSelected()) {
			osobine.add(OsobinaSobe.TV);
		}
		if (chckbxKlimaUredjaj.isSelected()) {
			osobine.add(OsobinaSobe.KLIMA_UREDJAJ);
		}
		if (chckbxBalkon.isSelected()) {
			osobine.add(OsobinaSobe.BALKON);
		}
		if (chckbxPusackaSoba.isSelected()) {
			osobine.add(OsobinaSobe.PUSACKA_SOBA);
		}
		if (chckbxNepusackaSoba.isSelected()) {
			osobine.add(OsobinaSobe.NEPUSACKA_SOBA);
		}
	}

}

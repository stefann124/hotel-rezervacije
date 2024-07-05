package izvjestajiFrames;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

import org.knowm.xchart.XChartPanel;

import charts.RezervacijePiechart;
import charts.SobePrihod;
import dostupnost.SobaDostupnost;
import izvjestajiLogika.RezervacijeDinamcki;
import view.MainFrame;

public class IzvjestajiRezervacije extends JFrame {
	protected JFrame parentFrame; 
	private JTextField textField;
	private JTextField textField_1;
	private JButton btnPotvrdi;
	private JPanel panel;
	private JLabel lblOdobrenih;
	private JLabel lblOtkazano;
	private JLabel lblOdbijeno;
	private JTextField textField_2;
	private JTextField textField_3;
	private JTextField textField_4;
	private JLabel lblObradjeno;
	private JLabel lblNeobradjeno;
	private JLabel lblUkupno;
	private JTextField textField_5;
	private JTextField textField_6;
	private JTextField textField_7;
	private JLabel lblPrihod;
	private JLabel lblRashod;
	private JLabel lblNet;
	private JTextField textField_8;
	private JTextField textField_9;
	private JTextField textField_10;
	private RezervacijeDinamcki logika = RezervacijeDinamcki.getInstance();
	private JPanel panel_1;
	private JPanel specialChartPanel;

    public IzvjestajiRezervacije(JFrame parentFrame) {
        
        super("Rezervacije Izvjestaj");
        this.parentFrame = parentFrame;

        
        setSize(1400, 700);
        setResizable(false);
        
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        
        GridBagLayout gridBagLayout = new GridBagLayout();
        gridBagLayout.columnWidths = new int[]{20, 0, 0, 0, 177, 0, 0, 50, 0, 0, 50, 0, 0, 50, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 20, 0};
        gridBagLayout.rowHeights = new int[]{15, 30, 30, 0, 0, 0, 15, 0};
        gridBagLayout.columnWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, Double.MIN_VALUE};
        gridBagLayout.rowWeights = new double[]{0.0, 0.0, 0.0, 0.0, 1.0, 1.0, 0.0, Double.MIN_VALUE};
        getContentPane().setLayout(gridBagLayout);
         
         JLabel lblOd = new JLabel("Od:");
         GridBagConstraints gbc_lblOd = new GridBagConstraints();
         gbc_lblOd.insets = new Insets(0, 0, 5, 5);
         gbc_lblOd.anchor = GridBagConstraints.EAST;
         gbc_lblOd.gridx = 3;
         gbc_lblOd.gridy = 1;
         getContentPane().add(lblOd, gbc_lblOd);
         
         textField_1 = new JTextField();
         GridBagConstraints gbc_textField_1 = new GridBagConstraints();
         gbc_textField_1.insets = new Insets(0, 0, 5, 5);
         gbc_textField_1.fill = GridBagConstraints.BOTH;
         gbc_textField_1.gridx = 4;
         gbc_textField_1.gridy = 1;
         getContentPane().add(textField_1, gbc_textField_1);
         textField_1.setColumns(10);
         
         lblOdobrenih = new JLabel("Potvrdjeno:");
         GridBagConstraints gbc_lblOdobrenih = new GridBagConstraints();
         gbc_lblOdobrenih.anchor = GridBagConstraints.EAST;
         gbc_lblOdobrenih.insets = new Insets(0, 0, 5, 5);
         gbc_lblOdobrenih.gridx = 6;
         gbc_lblOdobrenih.gridy = 1;
         getContentPane().add(lblOdobrenih, gbc_lblOdobrenih);
         
         textField_2 = new JTextField();
         GridBagConstraints gbc_textField_2 = new GridBagConstraints();
         gbc_textField_2.insets = new Insets(0, 0, 5, 5);
         gbc_textField_2.fill = GridBagConstraints.HORIZONTAL;
         gbc_textField_2.gridx = 7;
         gbc_textField_2.gridy = 1;
         getContentPane().add(textField_2, gbc_textField_2);
         textField_2.setColumns(10);
         
         lblObradjeno = new JLabel("Obradjeno:");
         GridBagConstraints gbc_lblObradjeno = new GridBagConstraints();
         gbc_lblObradjeno.anchor = GridBagConstraints.EAST;
         gbc_lblObradjeno.insets = new Insets(0, 0, 5, 5);
         gbc_lblObradjeno.gridx = 9;
         gbc_lblObradjeno.gridy = 1;
         getContentPane().add(lblObradjeno, gbc_lblObradjeno);
         
         textField_5 = new JTextField();
         GridBagConstraints gbc_textField_5 = new GridBagConstraints();
         gbc_textField_5.insets = new Insets(0, 0, 5, 5);
         gbc_textField_5.fill = GridBagConstraints.HORIZONTAL;
         gbc_textField_5.gridx = 10;
         gbc_textField_5.gridy = 1;
         getContentPane().add(textField_5, gbc_textField_5);
         textField_5.setColumns(10);
         
         lblPrihod = new JLabel("Prihod:");
         GridBagConstraints gbc_lblPrihod = new GridBagConstraints();
         gbc_lblPrihod.anchor = GridBagConstraints.EAST;
         gbc_lblPrihod.insets = new Insets(0, 0, 5, 5);
         gbc_lblPrihod.gridx = 12;
         gbc_lblPrihod.gridy = 1;
         getContentPane().add(lblPrihod, gbc_lblPrihod);
         
         textField_8 = new JTextField();
         GridBagConstraints gbc_textField_8 = new GridBagConstraints();
         gbc_textField_8.insets = new Insets(0, 0, 5, 5);
         gbc_textField_8.fill = GridBagConstraints.HORIZONTAL;
         gbc_textField_8.gridx = 13;
         gbc_textField_8.gridy = 1;
         getContentPane().add(textField_8, gbc_textField_8);
         textField_8.setColumns(10);
         
         JLabel lblDo = new JLabel("Do:");
         GridBagConstraints gbc_lblDo = new GridBagConstraints();
         gbc_lblDo.insets = new Insets(0, 0, 5, 5);
         gbc_lblDo.anchor = GridBagConstraints.EAST;
         gbc_lblDo.gridx = 3;
         gbc_lblDo.gridy = 2;
         getContentPane().add(lblDo, gbc_lblDo);
         
         textField = new JTextField();
         GridBagConstraints gbc_textField = new GridBagConstraints();
         gbc_textField.insets = new Insets(0, 0, 5, 5);
         gbc_textField.fill = GridBagConstraints.BOTH;
         gbc_textField.gridx = 4;
         gbc_textField.gridy = 2;
         getContentPane().add(textField, gbc_textField);
         textField.setColumns(10);
           
           lblOtkazano = new JLabel("Otkazano:");
           GridBagConstraints gbc_lblOtkazano = new GridBagConstraints();
           gbc_lblOtkazano.anchor = GridBagConstraints.EAST;
           gbc_lblOtkazano.insets = new Insets(0, 0, 5, 5);
           gbc_lblOtkazano.gridx = 6;
           gbc_lblOtkazano.gridy = 2;
           getContentPane().add(lblOtkazano, gbc_lblOtkazano);
           
           textField_3 = new JTextField();
           GridBagConstraints gbc_textField_3 = new GridBagConstraints();
           gbc_textField_3.insets = new Insets(0, 0, 5, 5);
           gbc_textField_3.fill = GridBagConstraints.HORIZONTAL;
           gbc_textField_3.gridx = 7;
           gbc_textField_3.gridy = 2;
           getContentPane().add(textField_3, gbc_textField_3);
           textField_3.setColumns(10);
           
           lblNeobradjeno = new JLabel("Neobradjeno:");
           GridBagConstraints gbc_lblNeobradjeno = new GridBagConstraints();
           gbc_lblNeobradjeno.anchor = GridBagConstraints.EAST;
           gbc_lblNeobradjeno.insets = new Insets(0, 0, 5, 5);
           gbc_lblNeobradjeno.gridx = 9;
           gbc_lblNeobradjeno.gridy = 2;
           getContentPane().add(lblNeobradjeno, gbc_lblNeobradjeno);
           
           textField_6 = new JTextField();
           GridBagConstraints gbc_textField_6 = new GridBagConstraints();
           gbc_textField_6.insets = new Insets(0, 0, 5, 5);
           gbc_textField_6.fill = GridBagConstraints.HORIZONTAL;
           gbc_textField_6.gridx = 10;
           gbc_textField_6.gridy = 2;
           getContentPane().add(textField_6, gbc_textField_6);
           textField_6.setColumns(10);
           
           lblRashod = new JLabel("Rashod:");
           GridBagConstraints gbc_lblRashod = new GridBagConstraints();
           gbc_lblRashod.anchor = GridBagConstraints.EAST;
           gbc_lblRashod.insets = new Insets(0, 0, 5, 5);
           gbc_lblRashod.gridx = 12;
           gbc_lblRashod.gridy = 2;
           getContentPane().add(lblRashod, gbc_lblRashod);
           
           textField_9 = new JTextField();
           GridBagConstraints gbc_textField_9 = new GridBagConstraints();
           gbc_textField_9.insets = new Insets(0, 0, 5, 5);
           gbc_textField_9.fill = GridBagConstraints.HORIZONTAL;
           gbc_textField_9.gridx = 13;
           gbc_textField_9.gridy = 2;
           getContentPane().add(textField_9, gbc_textField_9);
           textField_9.setColumns(10);
          
           btnPotvrdi = new JButton("Potvrdi");
           GridBagConstraints gbc_btnPotvrdi = new GridBagConstraints();
           gbc_btnPotvrdi.anchor = GridBagConstraints.WEST;
           gbc_btnPotvrdi.insets = new Insets(0, 0, 5, 5);
           gbc_btnPotvrdi.gridx = 4;
           gbc_btnPotvrdi.gridy = 3;
           getContentPane().add(btnPotvrdi, gbc_btnPotvrdi);
           
           lblOdbijeno = new JLabel("Odbijeno:");
           GridBagConstraints gbc_lblOdbijeno = new GridBagConstraints();
           gbc_lblOdbijeno.anchor = GridBagConstraints.EAST;
           gbc_lblOdbijeno.insets = new Insets(0, 0, 5, 5);
           gbc_lblOdbijeno.gridx = 6;
           gbc_lblOdbijeno.gridy = 3;
           getContentPane().add(lblOdbijeno, gbc_lblOdbijeno);
           
           textField_4 = new JTextField();
           GridBagConstraints gbc_textField_4 = new GridBagConstraints();
           gbc_textField_4.insets = new Insets(0, 0, 5, 5);
           gbc_textField_4.fill = GridBagConstraints.HORIZONTAL;
           gbc_textField_4.gridx = 7;
           gbc_textField_4.gridy = 3;
           getContentPane().add(textField_4, gbc_textField_4);
           textField_4.setColumns(10);
           
           lblUkupno = new JLabel("Ukupno:");
           GridBagConstraints gbc_lblUkupno = new GridBagConstraints();
           gbc_lblUkupno.anchor = GridBagConstraints.EAST;
           gbc_lblUkupno.insets = new Insets(0, 0, 5, 5);
           gbc_lblUkupno.gridx = 9;
           gbc_lblUkupno.gridy = 3;
           getContentPane().add(lblUkupno, gbc_lblUkupno);
           
           textField_7 = new JTextField();
           GridBagConstraints gbc_textField_7 = new GridBagConstraints();
           gbc_textField_7.insets = new Insets(0, 0, 5, 5);
           gbc_textField_7.fill = GridBagConstraints.HORIZONTAL;
           gbc_textField_7.gridx = 10;
           gbc_textField_7.gridy = 3;
           getContentPane().add(textField_7, gbc_textField_7);
           textField_7.setColumns(10);
           
           lblNet = new JLabel("Neto Prihod:");
           GridBagConstraints gbc_lblNet = new GridBagConstraints();
           gbc_lblNet.anchor = GridBagConstraints.EAST;
           gbc_lblNet.insets = new Insets(0, 0, 5, 5);
           gbc_lblNet.gridx = 12;
           gbc_lblNet.gridy = 3;
           getContentPane().add(lblNet, gbc_lblNet);
           
           textField_10 = new JTextField();
           GridBagConstraints gbc_textField_10 = new GridBagConstraints();
           gbc_textField_10.insets = new Insets(0, 0, 5, 5);
           gbc_textField_10.fill = GridBagConstraints.HORIZONTAL;
           gbc_textField_10.gridx = 13;
           gbc_textField_10.gridy = 3;
           getContentPane().add(textField_10, gbc_textField_10);
           textField_10.setColumns(10);
           
           panel_1 = new JPanel();
           GridBagConstraints gbc_panel_1 = new GridBagConstraints();
           gbc_panel_1.gridheight = 2;
           gbc_panel_1.gridwidth = 10;
           gbc_panel_1.insets = new Insets(0, 0, 5, 5);
           gbc_panel_1.fill = GridBagConstraints.BOTH;
           gbc_panel_1.gridx = 4;
           gbc_panel_1.gridy = 4;
           updatePieChart();
           getContentPane().add(this.specialChartPanel, gbc_panel_1);
         
         panel = new JPanel();
        
        
		
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                ((MainFrame) parentFrame).refreshTable();
            }
        });
        
        setButtons();
        disableFields();
        
        
        setResizable(false);
        pack();
        
        
        
        
        
       
    }

	private void setButtons() {
		
		//potvrdi uzme vrednosti iz fields, provjeri ako su datumi
		btnPotvrdi.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String datumOd = textField_1.getText();
				String datumDo = textField.getText();
				if (datumOd.matches("\\d{4}-\\d{2}-\\d{2}") && datumDo.matches("\\d{4}-\\d{2}-\\d{2}")) {
					LocalDate datumOdLocal = LocalDate.parse(datumOd);
					LocalDate datumDoLocal = LocalDate.parse(datumDo);
					//initTable(datumOdLocal, datumDoLocal);
					logika.updateAll(datumOd, datumDo);
					updateFields();
					
					
					
				} else {
					JOptionPane.showMessageDialog(null, "Unesite datume u formatu YYYY-MM-DD", "Info",
							JOptionPane.INFORMATION_MESSAGE);
				}
			}
		});
		
    	
    }
    public void init_table() {
	}

	
	private void disableFields() {
		
		textField_2.setEditable(false);
        textField_3.setEditable(false);
        textField_4.setEditable(false);
        textField_5.setEditable(false);
        textField_6.setEditable(false);
        textField_7.setEditable(false);
        textField_8.setEditable(false);
        textField_9.setEditable(false);
        textField_10.setEditable(false);
    
		
	}
	
	private void updateFields() {
		
		textField_2.setText(String.valueOf(logika.getPotvrdjeno()));
		textField_3.setText(String.valueOf(logika.getOtkazano()));
		textField_4.setText(String.valueOf(logika.getOdbijeno()));
		textField_5.setText(String.valueOf(logika.getUkupnoObradjenih()));
		textField_6.setText(String.valueOf(logika.getUkupnoNeobradjenih()));
		textField_7.setText(String.valueOf(logika.getUkupnoRezervacija()));
		textField_8.setText(String.valueOf(logika.getPrihod()));
		textField_9.setText(String.valueOf(logika.getRashod()));
		textField_10.setText(String.valueOf(logika.getNetoPrihod()));
    
	}
		
	private void updatePieChart() {
		this.specialChartPanel = RezervacijePiechart.getInstance().getPanel();
	}
	
}
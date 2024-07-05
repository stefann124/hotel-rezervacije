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

import charts.SobaricePieChart;
import charts.SobePrihod;
import dostupnost.SobaDostupnost;
import dostupnost.SobaricaDostupnost;
import view.MainFrame;

public class IzvjestajiSobarice extends JFrame {
	protected JTable table;
	protected JFrame parentFrame; 
	protected JScrollPane scrollPane;
	private JTextField textField;
	private JTextField textField_1;
	private JButton btnPotvrdi;
	private JPanel panel;
	private JPanel panel_1;
	private JPanel sobaricePieChart;

    public IzvjestajiSobarice(JFrame parentFrame) {
        
        super("Sobarice izvjestaji");
        this.parentFrame = parentFrame;

        
        setSize(1400, 700);
        setResizable(false);
        
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        
        GridBagLayout gridBagLayout = new GridBagLayout();
        gridBagLayout.columnWidths = new int[]{20, 0, 0, 0, 177, 369, 0, 20, 0};
        gridBagLayout.rowHeights = new int[]{15, 30, 30, 0, 0, 0, 15, 0};
        gridBagLayout.columnWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, Double.MIN_VALUE};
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
         
          btnPotvrdi = new JButton("Potvrdi");
         GridBagConstraints gbc_btnPotvrdi = new GridBagConstraints();
         gbc_btnPotvrdi.insets = new Insets(0, 0, 5, 5);
         gbc_btnPotvrdi.gridx = 1;
         gbc_btnPotvrdi.gridy = 2;
         getContentPane().add(btnPotvrdi, gbc_btnPotvrdi);
         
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
         
         panel = new JPanel();
         
         
        
         scrollPane = new JScrollPane();
        GridBagConstraints gbc_scrollPane = new GridBagConstraints();
        gbc_scrollPane.gridwidth = 5;
        gbc_scrollPane.insets = new Insets(0, 0, 5, 5);
        gbc_scrollPane.fill = GridBagConstraints.BOTH;
        gbc_scrollPane.gridx = 1;
        gbc_scrollPane.gridy = 4;
        getContentPane().add(scrollPane, gbc_scrollPane);
        
        table = new JTable();
        scrollPane.setViewportView(table);
        
        panel_1 = new JPanel();
        GridBagConstraints gbc_panel_1 = new GridBagConstraints();
        gbc_panel_1.gridheight = 5;
        gbc_panel_1.insets = new Insets(0, 0, 5, 5);
        gbc_panel_1.fill = GridBagConstraints.BOTH;
        gbc_panel_1.gridx = 6;
        gbc_panel_1.gridy = 1;
        
        sobaricePieChart = new SobaricePieChart().getPanel();
        getContentPane().add(panel_1, gbc_panel_1);
        panel_1.add(sobaricePieChart);
        
        
        table.setDefaultEditor(Object.class, null);
        
        
		
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                ((MainFrame) parentFrame).refreshTable();
            }
        });
        
        setButtons();
        
       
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
					initTable(datumOdLocal, datumDoLocal);
					
					
					
				} else {
					JOptionPane.showMessageDialog(null, "Unesite datume u formatu YYYY-MM-DD", "Info",
							JOptionPane.INFORMATION_MESSAGE);
				}
			}
		});
		
    	
    }
    public void init_table() {
	}

	public void initTable(LocalDate datumOd, LocalDate datumDo) {
		
		table.setModel(new javax.swing.table.DefaultTableModel(
                SobaricaDostupnost.getInstance().vratiSveSobariceIzvjestaj(datumOd, datumDo),
                new String[] { "Ime", "Prezime",  "Korisnicko Ime", "Broj spremljenih soba" }));
	
	}
		
		
	
}

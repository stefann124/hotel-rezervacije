package tables;

import javax.swing.*;

import view.MainFrame;

import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class MainTable extends JFrame {
	protected JTable table;
	protected JButton btnNewButton;
	protected JButton btnNewButton_1;
	protected JButton btnNewButton_2;
	protected JFrame parentFrame; 
	protected JScrollPane scrollPane;

    public MainTable(JFrame parentFrame) {
        
        super("Main Table");
        this.parentFrame = parentFrame;

        
        setSize(1400, 700);
        setResizable(false);
        
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        
        GridBagLayout gridBagLayout = new GridBagLayout();
        gridBagLayout.columnWidths = new int[]{20, 0, 0, 0, 0, 0, 0, 20, 0};
        gridBagLayout.rowHeights = new int[]{15, 0, 0, 0, 15, 0};
        gridBagLayout.columnWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, Double.MIN_VALUE};
        gridBagLayout.rowWeights = new double[]{0.0, 0.0, 0.0, 1.0, 0.0, Double.MIN_VALUE};
        getContentPane().setLayout(gridBagLayout);
        
         btnNewButton = new JButton("Dodaj");
        btnNewButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        	}
        });
        GridBagConstraints gbc_btnNewButton = new GridBagConstraints();
        gbc_btnNewButton.insets = new Insets(0, 0, 5, 5);
        gbc_btnNewButton.gridx = 1;
        gbc_btnNewButton.gridy = 2;
        getContentPane().add(btnNewButton, gbc_btnNewButton);
        
        btnNewButton_1 = new JButton("Edituj");
        GridBagConstraints gbc_btnNewButton_1 = new GridBagConstraints();
        gbc_btnNewButton_1.insets = new Insets(0, 0, 5, 5);
        gbc_btnNewButton_1.gridx = 2;
        gbc_btnNewButton_1.gridy = 2;
        getContentPane().add(btnNewButton_1, gbc_btnNewButton_1);
        
         btnNewButton_2 = new JButton("Izbrisi");
        GridBagConstraints gbc_btnNewButton_2 = new GridBagConstraints();
        gbc_btnNewButton_2.insets = new Insets(0, 0, 5, 5);
        gbc_btnNewButton_2.gridx = 3;
        gbc_btnNewButton_2.gridy = 2;
        getContentPane().add(btnNewButton_2, gbc_btnNewButton_2);
        
         scrollPane = new JScrollPane();
        GridBagConstraints gbc_scrollPane = new GridBagConstraints();
        gbc_scrollPane.gridwidth = 6;
        gbc_scrollPane.insets = new Insets(0, 0, 5, 5);
        gbc_scrollPane.fill = GridBagConstraints.BOTH;
        gbc_scrollPane.gridx = 1;
        gbc_scrollPane.gridy = 3;
        getContentPane().add(scrollPane, gbc_scrollPane);
        
        table = new JTable();
        scrollPane.setViewportView(table);
        
        
        table.setDefaultEditor(Object.class, null);
        
        
		
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                ((MainFrame) parentFrame).refreshTable();
            }
        });
        
        
       
    }

	private void setButtons() {
    	btnNewButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		
        	}
        });
        btnNewButton_1.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		
        		int row = table.getSelectedRow();
        		if(row == -1) {
        			JOptionPane.showMessageDialog(parentFrame, "Morate selektovati red u tabeli", "Greska", JOptionPane.WARNING_MESSAGE);
        			return;
        		}
        	}
        	
        });
        btnNewButton_2.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		
        		int row = table.getSelectedRow();
        		if(row == -1) {
        			JOptionPane.showMessageDialog(parentFrame, "Morate selektovati red u tabeli", "Greska", JOptionPane.WARNING_MESSAGE);
        			return;
        		}
        	}
        });
    }
    public void init_table() {
	}

	public void initTable() {
		
		
	}
}

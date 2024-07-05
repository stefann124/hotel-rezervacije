package tables;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class TableSobeIzvjestaji extends JFrame {
    private JTextField fromDateField;
    private JTextField toDateField;
    private JTable table;
    private DefaultTableModel tableModel;

    public TableSobeIzvjestaji() {
        
        setTitle("Date Range Table");
        setSize(1400, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout());

        // Panel for date input
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new FlowLayout(FlowLayout.LEFT));

        JLabel fromLabel = new JLabel("od:");
        fromDateField = new JTextField(10);
        JLabel toLabel = new JLabel("do:");
        toDateField = new JTextField(10);
        JButton refreshButton = new JButton("osvjezi");

        inputPanel.add(fromLabel);
        inputPanel.add(fromDateField);
        inputPanel.add(toLabel);
        inputPanel.add(toDateField);
        inputPanel.add(refreshButton);

        add(inputPanel, BorderLayout.NORTH);

        // Table setup
        tableModel = new DefaultTableModel();
        table = new JTable(tableModel);
        tableModel.addColumn("Column 1");
        tableModel.addColumn("Column 2");
        

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

       
        refreshButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String fromDateStr = fromDateField.getText();
                    String toDateStr = toDateField.getText();

                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

                    LocalDate fromDate = LocalDate.parse(fromDateStr, formatter);
                    LocalDate toDate = LocalDate.parse(toDateStr, formatter);

                    if (fromDate.isAfter(toDate)) {
                        JOptionPane.showMessageDialog(TableSobeIzvjestaji.this,
                                "The 'from' date cannot be after the 'to' date.",
                                "Invalid Date Range",
                                JOptionPane.ERROR_MESSAGE);
                    } else {
                        
                        tableUpdate(fromDate, toDate);
                    }
                } catch (DateTimeParseException ex) {
                    JOptionPane.showMessageDialog(TableSobeIzvjestaji.this,
                            "Invalid date format. Please use yyyy-MM-dd.",
                            "Invalid Date Format",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    private void tableUpdate(LocalDate fromDate, LocalDate toDate) {
        
        tableModel.setRowCount(0); // Clear existing data
        tableModel.addRow(new Object[]{"Sample Data 1", "Sample Data 2"});
        
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
            	TableSobeIzvjestaji mainFrame = new TableSobeIzvjestaji();
                mainFrame.setVisible(true);
            }
        });
    }
}

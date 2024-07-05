package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import net.miginfocom.swing.MigLayout;
import com.jgoodies.forms.layout.FormLayout;
import com.jgoodies.forms.layout.ColumnSpec;
import com.jgoodies.forms.layout.RowSpec;
import dostupnost.Dostupnost;

public class LoginDialog extends JDialog {
	
	Frame parent;
	private JButton btnConfirm;
	private static final long serialVersionUID = 1L;
    private JTextField textField;
    private JPasswordField passwordField;
	
	public LoginDialog(Frame parent) {
		super(parent, true);
		this.parent = parent;
		
		setTitle("Login");
		getContentPane().setLayout(new BorderLayout(0, 0));
		
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		
		
		
		JLayeredPane layeredPane = new JLayeredPane();
		getContentPane().add(layeredPane, BorderLayout.CENTER);
		GridBagLayout gbl_layeredPane = new GridBagLayout();
		gbl_layeredPane.columnWidths = new int[]{0, 0, 0, 0, 0};
		gbl_layeredPane.rowHeights = new int[]{0, 29, 29, 0, 0};
		gbl_layeredPane.columnWeights = new double[]{1.0, 0.0, 1.0, 0.0, Double.MIN_VALUE};
		gbl_layeredPane.rowWeights = new double[]{0.0, 0.0, 0.0, 1.0, Double.MIN_VALUE};
		layeredPane.setLayout(gbl_layeredPane);
		
		JLabel lblKorisnickoIme = new JLabel("Korisnicko Ime");
		GridBagConstraints gbc_lblKorisnickoIme = new GridBagConstraints();
		gbc_lblKorisnickoIme.anchor = GridBagConstraints.EAST;
		gbc_lblKorisnickoIme.insets = new Insets(0, 0, 5, 5);
		gbc_lblKorisnickoIme.gridx = 1;
		gbc_lblKorisnickoIme.gridy = 1;
		layeredPane.add(lblKorisnickoIme, gbc_lblKorisnickoIme);
		
		textField = new JTextField();
		GridBagConstraints gbc_textField = new GridBagConstraints();
		gbc_textField.insets = new Insets(0, 0, 5, 5);
		gbc_textField.fill = GridBagConstraints.BOTH;
		gbc_textField.gridx = 2;
		gbc_textField.gridy = 1;
		layeredPane.add(textField, gbc_textField);
		textField.setColumns(10);
		
		JLabel lblSifra = new JLabel("Sifra:");
		GridBagConstraints gbc_lblSifra = new GridBagConstraints();
		gbc_lblSifra.anchor = GridBagConstraints.EAST;
		gbc_lblSifra.insets = new Insets(0, 0, 5, 5);
		gbc_lblSifra.gridx = 1;
		gbc_lblSifra.gridy = 2;
		layeredPane.add(lblSifra, gbc_lblSifra);
		
		passwordField = new JPasswordField();
		GridBagConstraints gbc_passwordField = new GridBagConstraints();
		gbc_passwordField.insets = new Insets(0, 0, 5, 5);
		gbc_passwordField.fill = GridBagConstraints.BOTH;
		gbc_passwordField.gridx = 2;
		gbc_passwordField.gridy = 2;
		layeredPane.add(passwordField, gbc_passwordField);
		
		JPanel panel = new JPanel();
		panel.setBorder(null);
		GridBagConstraints gbc_panel = new GridBagConstraints();
		gbc_panel.anchor = GridBagConstraints.EAST;
		gbc_panel.insets = new Insets(0, 0, 0, 5);
		gbc_panel.fill = GridBagConstraints.VERTICAL;
		gbc_panel.gridx = 2;
		gbc_panel.gridy = 3;
		layeredPane.add(panel, gbc_panel);
		panel.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
		
		JButton btnCancel = new JButton("Cancel");
		
		btnCancel.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		
		
		panel.add(btnCancel);
		
		 btnConfirm = new JButton("Confirm");
		
		
		panel.add(btnConfirm);
		
		initialize();
	}
	    
	    

    

    public static void createLoginDialog(Frame parent) {
        
    	LoginDialog dialog = new LoginDialog(parent);
    	dialog.pack();
    	
    	dialog.setLocationRelativeTo(null);
    	dialog.setVisible(true);
    	
    	
    	
    }

    private static boolean validateLogin(String username, String password) {
        
        return "admin".equals(username) && "password".equals(password);
    }
    
    private void initialize() {
    	 btnConfirm.addActionListener(new ActionListener() {
    	        public void actionPerformed(ActionEvent e) {
    	            if (Dostupnost.getInstance().determineLogin(textField.getText(), passwordField.getText()) != null) {
    	                JOptionPane.showMessageDialog(LoginDialog.this, "Login successful");
    	                dispose();
    	            } else {
    	                JOptionPane.showMessageDialog(LoginDialog.this, "Invalid username or password", "Error", JOptionPane.ERROR_MESSAGE);
    	            }
    	        }
    	    });
    	
    }
    
   
}

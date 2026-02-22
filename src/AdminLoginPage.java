import javax.swing.*;
import java.awt.event.*;
import java.awt.Color;
import java.awt.Font;

public class AdminLoginPage extends JFrame {
    
    
	JTextField usernameField;
    JPasswordField passwordField;
    
    public AdminLoginPage() {
    	getContentPane().setBackground(new Color(255, 255, 255));
        setTitle("Admin Login");
        getContentPane().setLayout(null);
        setSize(1536, 864);

        JLabel lblNewLabel_6 = new JLabel("_________________________________________________________________________________________");
        lblNewLabel_6.setBounds(534, 442, 793, 13);
        getContentPane().add(lblNewLabel_6);
        
        JLabel lblUsername = new JLabel("Username:");
        lblUsername.setFont(new Font("Tahoma", Font.PLAIN, 14));
        lblUsername.setBounds(614, 263, 100, 30);
        getContentPane().add(lblUsername);
        
        usernameField = new JTextField();
        usernameField.setBackground(new Color(216, 216, 216));
        usernameField.setBounds(766, 266, 120, 30);
        getContentPane().add(usernameField);
        
        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setFont(new Font("Tahoma", Font.PLAIN, 14));
        lblPassword.setBounds(614, 331, 100, 30);
        getContentPane().add(lblPassword);
        
        passwordField = new JPasswordField();
        passwordField.setBackground(new Color(216, 216, 216));
        passwordField.setBounds(766, 334, 120, 30);
        getContentPane().add(passwordField);
        
        JButton loginButton = new JButton("Login");
        loginButton.setBounds(614, 407, 80, 30);
        getContentPane().add(loginButton);
        
        JButton btnNewButton = new JButton("Clear");
        btnNewButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		usernameField.setText("");
        		passwordField.setText("");
        		}
        });
        btnNewButton.setBounds(822, 407, 85, 30);
        getContentPane().add(btnNewButton);
        
        JLabel lblNewLabel = new JLabel("");
        lblNewLabel.setIcon(new ImageIcon("D:\\Mini project\\customer.png"));
        lblNewLabel.setBounds(807, 174, 55, 55);
        getContentPane().add(lblNewLabel);
        
        JLabel lblNewLabel_1 = new JLabel("Admin Login");
        lblNewLabel_1.setForeground(new Color(255, 0, 0));
        lblNewLabel_1.setFont(new Font("Stencil", Font.PLAIN, 19));
        lblNewLabel_1.setBounds(766, 119, 128, 30);
        getContentPane().add(lblNewLabel_1);
        
        JLabel lblNewLabel_2 = new JLabel("____________________________________________________________");
        lblNewLabel_2.setBounds(534, 193, 352, 13);
        getContentPane().add(lblNewLabel_2);
        
        JLabel lblNewLabel_3 = new JLabel("");
        lblNewLabel_3.setBounds(10, 96, 45, 13);
        getContentPane().add(lblNewLabel_3);
        
        JLabel lblNewLabel_2_1 = new JLabel("_________________________________________");
        lblNewLabel_2_1.setBounds(835, 193, 301, 13);
        getContentPane().add(lblNewLabel_2_1);
        
        JCheckBox chckbxNewCheckBox = new JCheckBox("Show Password");
        chckbxNewCheckBox.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		if(chckbxNewCheckBox.isSelected()) {
        			passwordField.setEchoChar((char)0);
        		}
        		else {
        			passwordField.setEchoChar('*');
        			
        		}
        	}
        });
        chckbxNewCheckBox.setBounds(924, 338, 128, 21);
        getContentPane().add(chckbxNewCheckBox);
        
        JLabel lblNewLabel_4 = new JLabel("New label");
        lblNewLabel_4.setIcon(new ImageIcon("D:\\Mini project\\Screenshot 2024-11-27 211844.png"));
        lblNewLabel_4.setBounds(410, 204, 128, 251);
        getContentPane().add(lblNewLabel_4);
        
        JLabel lblNewLabel_5 = new JLabel("New label");
        lblNewLabel_5.setIcon(new ImageIcon("D:\\Mini project\\Screenshot 2024-11-27 211844.png"));
        lblNewLabel_5.setBounds(974, 204, 128, 251);
        getContentPane().add(lblNewLabel_5);
        
        JButton ExitButton = new JButton("Back");
        ExitButton.setFont(new Font("Tahoma", Font.PLAIN, 10));
        ExitButton.setBounds(714, 407, 85, 30);
        getContentPane().add(ExitButton);
        
        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());
                checkAdminCredentials(username, password);
            }
        });
        
        ExitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new CarRentalSystem();
                dispose();
            }
        });
        setVisible(true);
    }
    
    private void checkAdminCredentials(String username, String password) {
        String adminUsername = "admin";
        String adminPassword = "admin";
        
        if (username.equals(adminUsername) && password.equals(adminPassword)) {
            new AdminPanel();  
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid Admin Credentials.");
        }
    }
}

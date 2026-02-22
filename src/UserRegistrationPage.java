import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
import java.awt.Font;
import java.awt.Color;

public class UserRegistrationPage extends JFrame {
    
    
	JTextField nameField, addressField, contactField, licenseField, aadharField, usernameField;
    JPasswordField passwordField;
    
    public UserRegistrationPage() {
    	getContentPane().setBackground(new Color(169, 243, 160));
        setTitle("User Registration");
        getContentPane().setLayout(null);
        setSize(1536, 864);
        
        JButton ExitButton = new JButton("Back");
        ExitButton.setFont(new Font("Times New Roman", Font.BOLD, 20));
        ExitButton.setBounds(712, 754, 85, 21);
        getContentPane().add(ExitButton);

        JLabel lblName = new JLabel("Name:");
        lblName.setForeground(new Color(20, 92, 89));
        lblName.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 18));
        lblName.setBounds(528, 148, 100, 30);
        getContentPane().add(lblName);
        
        nameField = new JTextField();
        nameField.setBounds(814, 150, 150, 30);
        getContentPane().add(nameField);
        
        JLabel lblAddress = new JLabel("Address:");
        lblAddress.setForeground(new Color(20, 92, 89));
        lblAddress.setBackground(new Color(255, 255, 0));
        lblAddress.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 18));
        lblAddress.setBounds(528, 228, 100, 30);
        getContentPane().add(lblAddress);
        
        addressField = new JTextField();
        addressField.setBounds(814, 230, 150, 30);
        getContentPane().add(addressField);
        
        JLabel lblContact = new JLabel("Contact Number:");
        lblContact.setForeground(new Color(20, 92, 89));
        lblContact.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 18));
        lblContact.setBounds(528, 307, 157, 30);
        getContentPane().add(lblContact);
        
        contactField = new JTextField();
        contactField.setBounds(814, 309, 150, 30);
        getContentPane().add(contactField);
        
        JLabel lblLicense = new JLabel("License ID:");
        lblLicense.setForeground(new Color(255, 255, 128));
        lblLicense.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 18));
        lblLicense.setBounds(528, 383, 157, 30);
        getContentPane().add(lblLicense);
        
        licenseField = new JTextField();
        licenseField.setBounds(814, 385, 150, 30);
        getContentPane().add(licenseField);
        
        JLabel lblAadhar = new JLabel("Aadhar ID:");
        lblAadhar.setForeground(new Color(255, 255, 128));
        lblAadhar.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 18));
        lblAadhar.setBounds(528, 459, 100, 30);
        getContentPane().add(lblAadhar);
        
        aadharField = new JTextField();
        aadharField.setBounds(814, 461, 150, 30);
        getContentPane().add(aadharField);
        
        JLabel lblUsername = new JLabel("Username:");
        lblUsername.setForeground(new Color(255, 255, 128));
        lblUsername.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 18));
        lblUsername.setBounds(528, 529, 100, 30);
        getContentPane().add(lblUsername);
        
        usernameField = new JTextField();
        usernameField.setBounds(814, 531, 150, 30);
        getContentPane().add(usernameField);
        
        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setForeground(new Color(255, 255, 128));
        lblPassword.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 18));
        lblPassword.setBounds(528, 593, 100, 30);
        getContentPane().add(lblPassword);
        
        passwordField = new JPasswordField();
        passwordField.setBounds(814, 595, 150, 30);
        getContentPane().add(passwordField);
        
        JButton registerButton = new JButton("Register");
        registerButton.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 18));
        registerButton.setBounds(589, 696, 100, 30);
        getContentPane().add(registerButton);
        
        JLabel lblNewLabel = new JLabel("Registration Page ");
        lblNewLabel.setForeground(new Color(166, 75, 2));
        lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 27));
        lblNewLabel.setBounds(589, 57, 250, 49);
        getContentPane().add(lblNewLabel);
        
        JButton btnNewButton = new JButton("Clear");
        btnNewButton.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 18));
        btnNewButton.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		nameField.setText("");
        		addressField.setText("");
        		contactField.setText("");
        		licenseField.setText("");
        		aadharField.setText("");
        		passwordField.setText("");
        		usernameField.setText("");
        		
        	}
        });
        btnNewButton.setBounds(789, 698, 105, 30);
        getContentPane().add(btnNewButton);
        
        JPanel panel = new JPanel();
        panel.setBackground(new Color(0, 238, 0));
        panel.setBounds(0, 0, 20, 864);
        getContentPane().add(panel);
        
        JPanel panel_1 = new JPanel();
        panel_1.setBackground(new Color(0, 238, 0));
        panel_1.setBounds(0, 0, 1536, 19);
        getContentPane().add(panel_1);
        
        JPanel panel_2 = new JPanel();
        panel_2.setBackground(new Color(0, 238, 0));
        panel_2.setBounds(1536, 0, 19, 864);
        getContentPane().add(panel_2);
        
        JPanel panel_3 = new JPanel();
        panel_3.setBackground(new Color(0, 238, 0));
        panel_3.setBounds(0, 864, 1536, 19);
        getContentPane().add(panel_3);
        
        JLabel lblNewLabel_1 = new JLabel("New label");
        lblNewLabel_1.setIcon(new ImageIcon("D:\\Mini project\\Cars.jpg"));
        lblNewLabel_1.setBounds(0, 0, 1536, 864);
        getContentPane().add(lblNewLabel_1);
        
        registerButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                saveUserDetails();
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
    
    private void saveUserDetails() {
        try {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/car_rental", "root", "RagaV@K24");
            PreparedStatement ps = con.prepareStatement("INSERT INTO users (name, address, contact_number, license_id, aadhar_id, username, password) VALUES (?, ?, ?, ?, ?, ?, ?)");
            ps.setString(1, nameField.getText());
            ps.setString(2, addressField.getText());
            ps.setString(3, contactField.getText());
            ps.setString(4, licenseField.getText());
            ps.setString(5, aadharField.getText());
            ps.setString(6, usernameField.getText());
            ps.setString(7, new String(passwordField.getPassword()));
            
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Registration Successful!");
            new CarRentalSystem();
            this.dispose();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

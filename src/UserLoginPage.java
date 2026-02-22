import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
import java.awt.Font;
import java.awt.Color;

public class UserLoginPage extends JFrame {
   
   
	JTextField usernameField;
    JPasswordField passwordField;
   
    public UserLoginPage() {
    getContentPane().setBackground(new Color(0, 255, 128));
        setTitle("User Login");
        setSize(1536, 864);
        getContentPane().setLayout(null);
           
           JButton ExitButton = new JButton("Back");
           ExitButton.setFont(new Font("Times New Roman", Font.BOLD, 20));
           ExitButton.setBounds(713, 538, 85, 36);
           getContentPane().add(ExitButton);

           JLabel lblPassword = new JLabel("Password:");
           lblPassword.setForeground(new Color(255, 255, 128));
           lblPassword.setBounds(529, 306, 147, 30);
           lblPassword.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 24));
           getContentPane().add(lblPassword);
         
          JLabel lblUsername = new JLabel("Username:");
          lblUsername.setForeground(new Color(255, 255, 128));
          lblUsername.setBounds(529, 230, 132, 30);
          lblUsername.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 22));
          getContentPane().add(lblUsername);
        
         JLabel lblNewLabel = new JLabel("Login to Account");
         lblNewLabel.setForeground(new Color(255, 255, 128));
         lblNewLabel.setBounds(606, 119, 242, 36);
         lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 27));
         getContentPane().add(lblNewLabel);
       
        usernameField = new JTextField();
        usernameField.setBounds(815, 232, 205, 34);
        getContentPane().add(usernameField);
       
        passwordField = new JPasswordField();
        passwordField.setBounds(815, 307, 205, 35);
        getContentPane().add(passwordField);
        
        JCheckBox chckbxNewCheckBox = new JCheckBox("Show Password");
        chckbxNewCheckBox.setForeground(new Color(255, 255, 128));
        chckbxNewCheckBox.setBackground(new Color(128, 128, 0));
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
        chckbxNewCheckBox.setBounds(1070, 314, 118, 28);
        getContentPane().add(chckbxNewCheckBox);
       
        JButton loginButton = new JButton("Login");
        loginButton.setFont(new Font("Times New Roman", Font.BOLD, 18));
        loginButton.setBounds(584, 445, 80, 48);
        getContentPane().add(loginButton);
       
        JPanel panel = new JPanel();
        panel.setBackground(new Color(0, 128, 255));
        panel.setBounds(0, 0, 938, 48);
        getContentPane().add(panel);
       
        JButton btnNewButton = new JButton("Clear");
        btnNewButton.setFont(new Font("Times New Roman", Font.BOLD, 18));
        btnNewButton.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
        usernameField.setText("");
        passwordField.setText("");
        }
        });
        btnNewButton.setBounds(853, 445, 85, 48);
        getContentPane().add(btnNewButton);
       
        JLabel lblNewLabel_1 = new JLabel("New label");
        lblNewLabel_1.setFont(new Font("Times New Roman", Font.BOLD, 20));
        lblNewLabel_1.setIcon(new ImageIcon("D:\\Mini project\\Lamborghini.jpg"));
        lblNewLabel_1.setBounds(0, 46, 1532, 781);
        getContentPane().add(lblNewLabel_1);
       
        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());
                checkCredentials(username, password);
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
   
    private void checkCredentials(String username, String password) {
        try {
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/car_rental", "root", "RagaV@K24");
            PreparedStatement ps = con.prepareStatement("SELECT * FROM users WHERE username = ? AND password = ?");
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
           
            if (rs.next()) {
                String name= rs.getString("name");
                new RentalPage(name); 
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Credentials.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
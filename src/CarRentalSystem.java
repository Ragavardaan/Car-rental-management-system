import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CarRentalSystem extends JFrame {
   

	public CarRentalSystem() {
    	getContentPane().setBackground(new Color(0, 128, 255));
        setTitle("Car Rental Management System");
        setBackground(new Color(231, 5, 34));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(0, 0, 1536, 864);

        getContentPane().setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

 
        JButton btnUserLogin = new JButton("User Login");
        btnUserLogin.setBackground(new Color(255, 255, 0));
        btnUserLogin.setFont(new Font("Malgun Gothic", Font.PLAIN, 15));
        btnUserLogin.setBounds(716, 414, 125, 61);

        JButton btnUserRegister = new JButton("User SignUp ");
        btnUserRegister.setBackground(new Color(255, 255, 0));
        btnUserRegister.setFont(new Font("Malgun Gothic", Font.PLAIN, 14));
        btnUserRegister.setBounds(708, 485, 149, 61);

        JButton btnAdminLogin = new JButton("Admin Login");
        btnAdminLogin.setBackground(new Color(0, 255, 128));
        btnAdminLogin.setFont(new Font("Malgun Gothic", Font.PLAIN, 14));
        btnAdminLogin.setBounds(10, 31, 125, 61);
        btnUserLogin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new UserLoginPage();
                dispose();
            }

        });
       
        btnUserRegister.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new UserRegistrationPage();
                dispose();
            }
        });
       
        btnAdminLogin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new AdminLoginPage();
                dispose();
            }
        });
       

        getContentPane().add(btnUserLogin);
        getContentPane().add(btnUserRegister);
        getContentPane().add(btnAdminLogin);
       
        JLabel lblNewLabel = new JLabel("New label");
        lblNewLabel.setBackground(new Color(255, 255, 255));
        lblNewLabel.setForeground(new Color(255, 255, 255));
        lblNewLabel.setIcon(new ImageIcon("D:\\Mini project\\2.jpg"));
        lblNewLabel.setBounds(-187, -363, 2001, 971);
        getContentPane().add(lblNewLabel);
       
        JLabel lblNewLabel_1 = new JLabel("");
        lblNewLabel_1.setIcon(new ImageIcon("D:\\Mini project\\Screenshot_22-10-2024_203135_www.sixt.com.jpeg"));
        lblNewLabel_1.setBounds(115, 594, 1229, 189);
        getContentPane().add(lblNewLabel_1);
       
        setSize(1536, 864);
        setVisible(true);
    }
   
    public static void main(String[] args) {
        new CarRentalSystem();
    }
}
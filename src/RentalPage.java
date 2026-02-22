import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class RentalPage extends JFrame {

    JComboBox<String> carTypeCombo, carNameCombo;
    private JTextField startDateField;
    private JTextField endDateField;
    private String userName;  

    public RentalPage(String userName) {
        this.userName = userName;
        Connection con;
        try {
            setTitle("Car Rental Page");
            getContentPane().setLayout(null);
            setSize(1536, 864);

            JLabel lblCarType = new JLabel("Car Type:");
            lblCarType.setForeground(new Color(255, 255, 128));
            lblCarType.setFont(new Font("Times New Roman", Font.BOLD, 18));
            lblCarType.setBounds(572, 248, 150, 30);
            getContentPane().add(lblCarType);
        
            carTypeCombo = new JComboBox<>(new String[] {"Mini", "Micro", "Sedan", "SUV"});
            carTypeCombo.setBounds(841, 250, 150, 30);
            carTypeCombo.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    updateCarNames();
                }
            });
            getContentPane().add(carTypeCombo);
        
            JLabel lblCarName = new JLabel("Car Name:");
            lblCarName.setFont(new Font("Times New Roman", Font.BOLD, 18));
            lblCarName.setForeground(new Color(255, 255, 128));
            lblCarName.setBounds(572, 328, 150, 30);
            getContentPane().add(lblCarName);
            
            carNameCombo = new JComboBox<>();
            carNameCombo.setBounds(841, 330, 150, 30);
            getContentPane().add(carNameCombo);
            
            JLabel lblStartDate = new JLabel("Start Date (yyyy-mm-dd):");
            lblStartDate.setFont(new Font("Times New Roman", Font.BOLD, 18));
            lblStartDate.setForeground(new Color(255, 255, 128));
            lblStartDate.setBounds(572, 415, 215, 30);
            getContentPane().add(lblStartDate);

            startDateField = new JTextField();
            startDateField.setBounds(841, 418, 150, 30);
            getContentPane().add(startDateField);

            JLabel lblEndDate = new JLabel("End Date (yyyy-mm-dd):");
            lblEndDate.setFont(new Font("Times New Roman", Font.BOLD, 18));
            lblEndDate.setForeground(new Color(255, 255, 128));
            lblEndDate.setBounds(572, 492, 215, 30);
            getContentPane().add(lblEndDate);
            
            endDateField = new JTextField();
            endDateField.setBounds(841, 495, 150, 30);
            getContentPane().add(endDateField);

            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/car_rental", "root", "RagaV@K24");
            Statement stmt = con.createStatement();
            String sql = "SELECT name FROM cars";
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                String carName = rs.getString("name");
                carNameCombo.addItem(carName); 
            }

            rs.close();
            stmt.close();
            con.close();
        
            JButton rentButton = new JButton("Rent");
            rentButton.setFont(new Font("Times New Roman", Font.BOLD, 17));
            rentButton.setBounds(655, 605, 208, 73);
            getContentPane().add(rentButton);
            
            JLabel lblNewLabel_1 = new JLabel("Rent Your Favourite!");
            lblNewLabel_1.setForeground(new Color(255, 255, 128));
            lblNewLabel_1.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 25));
            lblNewLabel_1.setBounds(655, 118, 252, 65);
            getContentPane().add(lblNewLabel_1);
            
            JLabel lblNewLabel = new JLabel("New label");
            lblNewLabel.setIcon(new ImageIcon("D:\\Mini project\\Chevorlet.jpg"));
            lblNewLabel.setBounds(0, 0, 1536, 864);
            getContentPane().add(lblNewLabel);
            
            rentButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    generateBill();
                }
            });
            
            setVisible(true);
        } catch (SQLException e1) {
            e1.printStackTrace();
        }
    }
    
    private void updateCarNames() {
        String carType = carTypeCombo.getSelectedItem().toString();
        carNameCombo.removeAllItems();
        
        try {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/car_rental", "root", "RagaV@K24");
            PreparedStatement ps = con.prepareStatement("SELECT name FROM cars WHERE type = ? and status='available'");
            ps.setString(1, carType);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                carNameCombo.addItem(rs.getString("name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    
    private void generateBill() {
        String carName = carNameCombo.getSelectedItem().toString();
        String carType = carTypeCombo.getSelectedItem().toString();
        String startDateString = startDateField.getText();
        String endDateString = endDateField.getText();
        
        double rentPerDay = 0;
        long daysRented = 0;
        double totalAmount = 0;
        
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date startDate = sdf.parse(startDateString);
            Date endDate = sdf.parse(endDateString);
            sdf.setLenient(false); 
            try {
                    sdf.parse(startDateString);
                    sdf.parse(endDateString);
                } catch (ParseException e) {
                	JOptionPane.showMessageDialog(this, "Date should be given correctly.", "Error", JOptionPane.ERROR_MESSAGE);
            		return;
            }
            long differenceInMillis = endDate.getTime() - startDate.getTime();
            daysRented = differenceInMillis / (1000 * 60 * 60 * 24);

            if (daysRented <= 0) {
                JOptionPane.showMessageDialog(this, "End date must be after start date.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/car_rental", "root", "RagaV@K24");
            PreparedStatement ps = con.prepareStatement("SELECT rent_per_day FROM cars WHERE name = ?");
            ps.setString(1, carName);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                rentPerDay = rs.getDouble("rent_per_day");
            }
            rs.close();
            ps.close();

            totalAmount = rentPerDay * daysRented;

            ps = con.prepareStatement("INSERT INTO rentals ( user_name,car_name, car_type, days, total_amount) VALUES (?,?, ?, ?, ?)");
            ps.setString(1, userName);
            ps.setString(2, carName);
            ps.setString(3, carType);
            ps.setLong(4, daysRented);
            ps.setDouble(5, totalAmount);
            ps.executeUpdate();
            
            ps = con.prepareStatement("UPDATE cars SET status = 'rented' WHERE name = ?");
            ps.setString(1, carName);
            ps.executeUpdate();

            ps.close();
            con.close();

            displayBill(carName, carType, daysRented, totalAmount);
            dispose();  
        } catch (ParseException e) {
            JOptionPane.showMessageDialog(this, "Invalid date format. Please use yyyy-mm-dd.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void displayBill(String carName, String carType, long daysRented, double totalAmount) {
        JFrame billFrame = new JFrame("Bill");
        billFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        billFrame.setSize(400, 300);

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int x = (screenSize.width - billFrame.getWidth()) / 2;
        int y = (screenSize.height - billFrame.getHeight()) / 2;
        billFrame.setLocation(x, y);

        JPanel billPanel = new JPanel();
        billPanel.setLayout(null); 

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(10, 10, 100, 25);
        billPanel.add(nameLabel);

        JLabel userNameLabel = new JLabel(userName);
        userNameLabel.setBounds(120, 10, 250, 25);
        billPanel.add(userNameLabel);

        JLabel carRentedLabel = new JLabel("Car Rented:");
        carRentedLabel.setBounds(10, 40, 100, 25);
        billPanel.add(carRentedLabel);

        JLabel carNameLabel = new JLabel(carName);
        carNameLabel.setBounds(120, 40, 250, 25);
        billPanel.add(carNameLabel);

        JLabel carTypeLabel = new JLabel("Car Type:");
        carTypeLabel.setBounds(10, 70, 100, 25);
        billPanel.add(carTypeLabel);

        JLabel carTypeValueLabel = new JLabel(carType);
        carTypeValueLabel.setBounds(120, 70, 250, 25);
        billPanel.add(carTypeValueLabel);

        JLabel daysRentedLabel = new JLabel("Days rented:");
        daysRentedLabel.setBounds(10, 100, 200, 25);
        billPanel.add(daysRentedLabel);

        JLabel daysValueLabel = new JLabel(daysRented + " ");
        daysValueLabel.setBounds(220, 100, 100, 25);
        billPanel.add(daysValueLabel);

        JLabel totalAmountLabel = new JLabel("Total Amount:");
        totalAmountLabel.setBounds(10, 130, 100, 25);
        billPanel.add(totalAmountLabel);

        JLabel totalAmountValueLabel = new JLabel("Rs. " + totalAmount);
        totalAmountValueLabel.setBounds(120, 130, 250, 25);
        billPanel.add(totalAmountValueLabel);

        JButton exitButton = new JButton("Exit");
        exitButton.setBounds(150, 170, 100, 30);

        exitButton.addActionListener(new ActionListener() {
        	@Override
            public void actionPerformed(ActionEvent e) {
            	new CarRentalSystem();
            }

        });

        billPanel.add(exitButton);

        billFrame.getContentPane().add(billPanel);
        billFrame.setVisible(true);
    }
}

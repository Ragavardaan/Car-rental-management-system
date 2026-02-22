import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.event.*;
import java.sql.*;
import java.awt.Font;

public class AdminPanel extends JFrame {
    
    
	JTextField carNameField, carTypeField, carRentField;
    DefaultTableModel tableModel;
    JComboBox<String> carTypeCombo;
    
    public AdminPanel() {
        setTitle("Admin Panel");
        getContentPane().setLayout(null);
        setSize(1536, 864);

        
        JLabel lblCarType = new JLabel("Car Type:");
        lblCarType.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 18));
        lblCarType.setBounds(535, 47, 100, 30);
        getContentPane().add(lblCarType);
        
        carTypeCombo = new JComboBox<>(new String[] {"Mini", "Micro", "Sedan", "SUV"});
        carTypeCombo.setBounds(799, 49, 150, 30);
        getContentPane().add(carTypeCombo);
        
        JLabel lblCarName = new JLabel("Car Name:");
        lblCarName.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 18));
        lblCarName.setBounds(535, 119, 100, 30);
        getContentPane().add(lblCarName);
        
        carNameField = new JTextField();
        carNameField.setBounds(799, 122, 150, 30);
        getContentPane().add(carNameField);
        
        JLabel lblRent = new JLabel("Rent per Day:");
        lblRent.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 18));
        lblRent.setBounds(535, 181, 138, 30);
        getContentPane().add(lblRent);
        
        carRentField = new JTextField();
        carRentField.setBounds(799, 184, 150, 30);
        getContentPane().add(carRentField);
        
        JButton addCarButton = new JButton("Add Car");
        addCarButton.setBounds(472, 248, 100, 30);
        getContentPane().add(addCarButton);
        
        JButton removeCarButton = new JButton("Remove Car");
        removeCarButton.setBounds(672, 248, 120, 30);
        getContentPane().add(removeCarButton);
        
        JButton updateCarButton = new JButton("Update Car");
        updateCarButton.setBounds(878, 248, 120, 30);
        getContentPane().add(updateCarButton);
        
        JButton viewUsersButton = new JButton("View Users");
        viewUsersButton.setBounds(472, 315, 120, 30);
        getContentPane().add(viewUsersButton);
        
        JButton viewCarsButton = new JButton("View Cars");
        viewCarsButton.setBounds(672, 315, 120, 30);
        getContentPane().add(viewCarsButton);
        
        JButton viewRentedCarsButton = new JButton("View Rented Cars");
        viewRentedCarsButton.setBounds(838, 315, 160, 30);
        getContentPane().add(viewRentedCarsButton);
        
        JButton ExitButton = new JButton("Exit");
        ExitButton.setBounds(672, 355, 120, 21);
        getContentPane().add(ExitButton);
        
        JButton returnCarButton = new JButton("Return Car");
        returnCarButton.setBounds(672, 396, 120, 30);
        getContentPane().add(returnCarButton);

        returnCarButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                returnCar();
            }
        });

        
        addCarButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addCar();
            }
        });
        
        removeCarButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                removeCar();
            }
        });
        
        updateCarButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                updateCar();
            }
        });
        
        viewUsersButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                viewUsers();
            }
        });
        
        viewCarsButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                viewCars();
            }
        });
        
        viewRentedCarsButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                viewRentedCars();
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
    
    private void addCar() {
        try {
        	Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/car_rental", "root", "RagaV@K24");
            PreparedStatement ps = con.prepareStatement("INSERT INTO cars (type, name, rent_per_day) VALUES (?, ?, ?)");
            ps.setString(1, carTypeCombo.getSelectedItem().toString());
            ps.setString(2, carNameField.getText());
            ps.setString(3, carRentField.getText());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Car Added Successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    private void removeCar() {
        try {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/car_rental", "root", "RagaV@K24");
            PreparedStatement ps = con.prepareStatement("DELETE FROM cars WHERE name = ?");
            ps.setString(1, carNameField.getText());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Car Removed Successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    private void updateCar() {
        try {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/car_rental", "root", "RagaV@K24");
            PreparedStatement ps = con.prepareStatement("UPDATE cars SET type = ?, rent_per_day = ? WHERE name = ?");
            ps.setString(1, carTypeCombo.getSelectedItem().toString());
            ps.setString(2, carRentField.getText());
            ps.setString(3, carNameField.getText());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Car Updated Successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    private void viewUsers() {
        try {
            String[] Usercolumn = {"ID", "Name", "Contact number", "Address", "License Id", "Aadhar number"};
            tableModel = new DefaultTableModel(Usercolumn, 0);
            JTable dataTable1 = new JTable(tableModel);
            JScrollPane scrollPane = new JScrollPane(dataTable1);
            scrollPane.setBounds(472, 430, 500, 300);
            getContentPane().add(scrollPane);
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/car_rental", "root", "RagaV@K24");
            PreparedStatement ps = con.prepareStatement("SELECT * FROM users");
            ResultSet rs = ps.executeQuery();
            tableModel.setRowCount(0); 
                  
            while (rs.next()) {
                int id = rs.getInt("user_id");
                String name = rs.getString("name");
                String address = rs.getString("address");
                String License = rs.getString("license_id");
                String aadhar = rs.getString("aadhar_id");
                String cno = rs.getString("contact_number");
                tableModel.addRow(new Object[]{id, name, cno,address,License,aadhar});
            }
            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error retrieving users: " + e.getMessage());
        }
    }
    
    private void viewCars() {
        try {
        	String[] Carcolumn = {"ID", "Name", "Type", "Rent/Day", "Status"};
        	tableModel = new DefaultTableModel(Carcolumn, 0);
            JTable dataTable2 = new JTable(tableModel);
            JScrollPane scrollPane = new JScrollPane(dataTable2);
            scrollPane.setBounds(472, 430, 500, 300);
            getContentPane().add(scrollPane);
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/car_rental", "root", "RagaV@K24");
            PreparedStatement ps = con.prepareStatement("SELECT * FROM cars");
            ResultSet rs = ps.executeQuery();
            tableModel.setRowCount(0);
            
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String type = rs.getString("type");
                double rent = rs.getDouble("rent_per_day");
                String status = rs.getString("status");
                tableModel.addRow(new Object[]{id, name, type, rent, status});
            }
            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error retrieving cars: " + e.getMessage());
        }
    }
    
    private void viewRentedCars() {
        try {
            String[] Rentalcolumn = {"ID", "Car Name", "User name", "Days", "Total amount"};
            tableModel = new DefaultTableModel(Rentalcolumn, 0);
            JTable dataTable3 = new JTable(tableModel);
            JScrollPane scrollPane = new JScrollPane(dataTable3);
            scrollPane.setBounds(472, 430, 500, 300);
            getContentPane().add(scrollPane);
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/car_rental", "root", "RagaV@K24");
            PreparedStatement ps= con.prepareStatement("DELETE FROM rentals WHERE car_name IN (SELECT name FROM cars WHERE status = 'available')");
            ps.executeUpdate();
            ps = con.prepareStatement("SELECT * FROM rentals");
            ResultSet rs = ps.executeQuery();
            tableModel.setRowCount(0); 

            while (rs.next()) {
                int id = rs.getInt("id");
                String carName = rs.getString("car_name");
                String userName = rs.getString("user_name");
                int rentalDate = rs.getInt("days");
                double rent = rs.getDouble("total_amount");
                tableModel.addRow(new Object[]{id, carName, userName, rentalDate,rent});
            }
            
            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error retrieving rented cars: " + e.getMessage());
        }
    }
    
    private void returnCar() {
        try {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/car_rental", "root", "RagaV@K24");
            PreparedStatement ps = con.prepareStatement("UPDATE cars SET status = 'available' WHERE name = ?");
            ps.setString(1, carNameField.getText());
            int rowsUpdated = ps.executeUpdate();

            if (rowsUpdated > 0) {
                JOptionPane.showMessageDialog(this, "Car Returned Successfully!");
            } else {
                JOptionPane.showMessageDialog(this, "Car not found or already returned.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error while returning car: " + e.getMessage());
        }
    }
}

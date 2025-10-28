import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class DoctorGUI extends JFrame {
    // UI Components
    JTextField txtId, txtName, txtSpec, txtPhone;
    JTextArea txtDisplay;
    Connection con;

    public DoctorGUI() {
        // Database Connection
        connect();

        // Frame setup
        setTitle("Hospital Management - Doctor Table");
        setSize(500, 500);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel lblId = new JLabel("Doctor ID:");
        lblId.setBounds(30, 30, 100, 25);
        add(lblId);
        txtId = new JTextField();
        txtId.setBounds(150, 30, 150, 25);
        add(txtId);

        JLabel lblName = new JLabel("Name:");
        lblName.setBounds(30, 70, 100, 25);
        add(lblName);
        txtName = new JTextField();
        txtName.setBounds(150, 70, 150, 25);
        add(txtName);

        JLabel lblSpec = new JLabel("Specialization:");
        lblSpec.setBounds(30, 110, 100, 25);
        add(lblSpec);
        txtSpec = new JTextField();
        txtSpec.setBounds(150, 110, 150, 25);
        add(txtSpec);

        JLabel lblPhone = new JLabel("Phone:");
        lblPhone.setBounds(30, 150, 100, 25);
        add(lblPhone);
        txtPhone = new JTextField();
        txtPhone.setBounds(150, 150, 150, 25);
        add(txtPhone);

        // Buttons
        JButton btnAdd = new JButton("Add");
        btnAdd.setBounds(30, 200, 100, 30);
        add(btnAdd);

        JButton btnUpdate = new JButton("Update");
        btnUpdate.setBounds(140, 200, 100, 30);
        add(btnUpdate);

        JButton btnDelete = new JButton("Delete");
        btnDelete.setBounds(250, 200, 100, 30);
        add(btnDelete);

        JButton btnView = new JButton("View All");
        btnView.setBounds(360, 200, 100, 30);
        add(btnView);

        txtDisplay = new JTextArea();
        JScrollPane scroll = new JScrollPane(txtDisplay);
        scroll.setBounds(30, 250, 430, 180);
        add(scroll);

        // Button Actions
        btnAdd.addActionListener(e -> addDoctor());
        btnView.addActionListener(e -> viewDoctors());
        btnUpdate.addActionListener(e -> updateDoctor());
        btnDelete.addActionListener(e -> deleteDoctor());

        setVisible(true);
    }

    // Database Connection
    private void connect() {
        try {
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hospitaldb", "root", "your_password"); // 🔹 change password
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database Connection Failed: " + e.getMessage());
        }
    }

    // Add Doctor
    private void addDoctor() {
        String name = txtName.getText();
        String spec = txtSpec.getText();
        String phone = txtPhone.getText();

        try {
            String sql = "INSERT INTO Doctor(Name, Specialization, Phone) VALUES (?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, name);
            pst.setString(2, spec);
            pst.setString(3, phone);
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Doctor Added Successfully!");
            clearFields();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    // View All Doctors
    private void viewDoctors() {
        txtDisplay.setText("");
        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM Doctor");
            while (rs.next()) {
                txtDisplay.append(
                    rs.getInt("DoctorID") + " | " +
                    rs.getString("Name") + " | " +
                    rs.getString("Specialization") + " | " +
                    rs.getString("Phone") + "\n"
                );
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    // Update Doctor
    private void updateDoctor() {
        try {
            String sql = "UPDATE Doctor SET Name=?, Specialization=?, Phone=? WHERE DoctorID=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, txtName.getText());
            pst.setString(2, txtSpec.getText());
            pst.setString(3, txtPhone.getText());
            pst.setInt(4, Integer.parseInt(txtId.getText()));
            int rows = pst.executeUpdate();
            if (rows > 0)
                JOptionPane.showMessageDialog(this, "Doctor Updated Successfully!");
            else
                JOptionPane.showMessageDialog(this, "Doctor ID not found.");
            clearFields();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    // Delete Doctor
    private void deleteDoctor() {
        try {
            String sql = "DELETE FROM Doctor WHERE DoctorID=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, Integer.parseInt(txtId.getText()));
            int rows = pst.executeUpdate();
            if (rows > 0)
                JOptionPane.showMessageDialog(this, "Doctor Deleted Successfully!");
            else
                JOptionPane.showMessageDialog(this, "Doctor ID not found.");
            clearFields();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    // Clear Input Fields
    private void clearFields() {
        txtId.setText("");
        txtName.setText("");
        txtSpec.setText("");
        txtPhone.setText("");
    }

    // Main
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DoctorGUI());
    }
}

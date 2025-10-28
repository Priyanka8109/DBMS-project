import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class DoctorManagement extends JFrame {
    // GUI components
    private JTextField txtDoctorID, txtName, txtSpecialization, txtPhone;
    private JTextArea txtArea;
    private JButton btnAdd, btnUpdate, btnDelete, btnView;

    // Database credentials
    private final String URL = "jdbc:mysql://localhost:3306/hospital_db";
    private final String USER = "root"; // your MySQL username
    private final String PASS = "Priyanka*8109";     // your MySQL password

    public DoctorManagement() {
        // Frame setup
        setTitle("Hospital Management - Doctor Table");
        setSize(600, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        // Labels and text fields
        gbc.gridx = 0; gbc.gridy = 0; add(new JLabel("Doctor ID:"), gbc);
        txtDoctorID = new JTextField(15);
        gbc.gridx = 1; add(txtDoctorID, gbc);

        gbc.gridx = 0; gbc.gridy = 1; add(new JLabel("Name:"), gbc);
        txtName = new JTextField(15);
        gbc.gridx = 1; add(txtName, gbc);

        gbc.gridx = 0; gbc.gridy = 2; add(new JLabel("Specialization:"), gbc);
        txtSpecialization = new JTextField(15);
        gbc.gridx = 1; add(txtSpecialization, gbc);

        gbc.gridx = 0; gbc.gridy = 3; add(new JLabel("Phone:"), gbc);
        txtPhone = new JTextField(15);
        gbc.gridx = 1; add(txtPhone, gbc);

        // Buttons
        btnAdd = new JButton("Add");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnView = new JButton("View All");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnView);

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        add(buttonPanel, gbc);

        // Text area
        txtArea = new JTextArea(10, 40);
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        add(new JScrollPane(txtArea), gbc);

        // Button actions
        btnAdd.addActionListener(e -> addDoctor());
        btnUpdate.addActionListener(e -> updateDoctor());
        btnDelete.addActionListener(e -> deleteDoctor());
        btnView.addActionListener(e -> viewDoctors());

        setVisible(true);
    }

    // Database connection method
    private Connection connect() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASS);
    }

    // Add Doctor
    private void addDoctor() {
        try (Connection con = connect()) {
            String query = "INSERT INTO doctor (doctor_id, name, specialization, phone) VALUES (?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, Integer.parseInt(txtDoctorID.getText()));
            pst.setString(2, txtName.getText());
            pst.setString(3, txtSpecialization.getText());
            pst.setString(4, txtPhone.getText());
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Doctor added successfully!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    // Update Doctor
    private void updateDoctor() {
        try (Connection con = connect()) {
            String query = "UPDATE doctor SET name=?, specialization=?, phone=? WHERE doctor_id=?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, txtName.getText());
            pst.setString(2, txtSpecialization.getText());
            pst.setString(3, txtPhone.getText());
            pst.setInt(4, Integer.parseInt(txtDoctorID.getText()));
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Doctor updated successfully!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    // Delete Doctor
    private void deleteDoctor() {
        try (Connection con = connect()) {
            String query = "DELETE FROM doctor WHERE doctor_id=?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, Integer.parseInt(txtDoctorID.getText()));
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Doctor deleted successfully!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    // View All Doctors
    private void viewDoctors() {
        try (Connection con = connect()) {
            String query = "SELECT * FROM doctor";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);
            txtArea.setText("");
            while (rs.next()) {
                txtArea.append("ID: " + rs.getInt("doctor_id") +
                        ", Name: " + rs.getString("name") +
                        ", Specialization: " + rs.getString("specialization") +
                        ", Phone: " + rs.getString("phone") + "\n");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new DoctorManagement();
    }
}


import javax.swing.*;
import java.sql.*;

public class vaccancy_pre_stat {

    static JTextField name = new JTextField();
    static JTextField email = new JTextField();
    static JTextField phone = new JTextField();
    static JTextField qualification = new JTextField();
    static JTextField skills = new JTextField();
    static JTextField experience = new JTextField();
    static JTextField resume = new JTextField();

    public static void main(String[] args) {
        JFrame frame = new JFrame("Candidate Registration");
        frame.setLayout(null);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(20, 20, 100, 30);
        name.setBounds(130, 20, 200, 30);
        frame.add(nameLabel);
        frame.add(name);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(20, 60, 100, 30);
        email.setBounds(130, 60, 200, 30);
        frame.add(emailLabel);
        frame.add(email);

        JLabel phoneLabel = new JLabel("Phone:");
        phoneLabel.setBounds(20, 100, 100, 30);
        phone.setBounds(130, 100, 200, 30);
        frame.add(phoneLabel);
        frame.add(phone);

        JLabel qualificationLabel = new JLabel("Qualification:");
        qualificationLabel.setBounds(20, 140, 100, 30);
        qualification.setBounds(130, 140, 200, 30);
        frame.add(qualificationLabel);
        frame.add(qualification);

        JLabel skillsLabel = new JLabel("Skills:");
        skillsLabel.setBounds(20, 180, 100, 30);
        skills.setBounds(130, 180, 200, 30);
        frame.add(skillsLabel);
        frame.add(skills);

        JLabel experienceLabel = new JLabel("Experience:");
        experienceLabel.setBounds(20, 220, 100, 30);
        experience.setBounds(130, 220, 200, 30);
        frame.add(experienceLabel);
        frame.add(experience);

        JLabel resumeLabel = new JLabel("Resume:");
        resumeLabel.setBounds(20, 260, 100, 30);
        resume.setBounds(130, 260, 200, 30);
        frame.add(resumeLabel);
        frame.add(resume);

        JButton register = new JButton("Register");
        JButton reset = new JButton("Reset");
        register.setBounds(60, 320, 120, 30);
        reset.setBounds(200, 320, 120, 30);
        frame.add(register);
        frame.add(reset);

        register.addActionListener(e -> save());

        reset.addActionListener(e -> {
            name.setText("");
            email.setText("");
            phone.setText("");
            qualification.setText("");
            skills.setText("");
            experience.setText("");
            resume.setText("");
        });

        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    static void save() {
        String url = "jdbc:mysql://127.0.0.1:3306/cand_regi";

        String query = "INSERT INTO candidate VALUES(?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DriverManager.getConnection(url, "root", "root");
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, name.getText());
            ps.setString(2, email.getText());
            ps.setString(3, phone.getText());
            ps.setString(4, qualification.getText());
            ps.setString(5, skills.getText());
            ps.setString(6, experience.getText());
            ps.setString(7, resume.getText());

            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Candidate Registered");

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
        }
    }
}
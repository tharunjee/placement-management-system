import javax.swing.*;

public class AdminDashboardUI {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Admin Dashboard - Add Company");
        frame.setSize(400, 350);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel l1 = new JLabel("Company Name:");
        l1.setBounds(30, 40, 120, 25);
        JTextField tName = new JTextField();
        tName.setBounds(160, 40, 180, 25);

        JLabel l2 = new JLabel("Min CGPA:");
        l2.setBounds(30, 80, 120, 25);
        JTextField tCgpa = new JTextField();
        tCgpa.setBounds(160, 80, 180, 25);

        JLabel l3 = new JLabel("Required Skills:");
        l3.setBounds(30, 120, 120, 25);
        JTextField tSkills = new JTextField();
        tSkills.setBounds(160, 120, 180, 25);

        JLabel l4 = new JLabel("Min Arrears:");
        l4.setBounds(30, 160, 120, 25);
        JTextField tArr = new JTextField();
        tArr.setBounds(160, 160, 180, 25);

        JButton btnAdd = new JButton("Add Company");
        btnAdd.setBounds(130, 200, 120, 35);

        JButton backBtn = new JButton("Back");
        backBtn.setBounds(140, 245, 100, 30);

        frame.add(l1); frame.add(tName);
        frame.add(l2); frame.add(tCgpa);
        frame.add(l3); frame.add(tSkills);
        frame.add(l4); frame.add(tArr);
        frame.add(btnAdd);
        frame.add(backBtn);

        btnAdd.addActionListener(e -> {
            try {
                String name = tName.getText().trim();
                String cgpaStr = tCgpa.getText().trim();
                String arrStr = tArr.getText().trim();
                String skills = tSkills.getText().trim();

                if (!ValidationUtil.isNotEmpty(name) || !ValidationUtil.isNotEmpty(cgpaStr) ||
                    !ValidationUtil.isNotEmpty(arrStr) || !ValidationUtil.isNotEmpty(skills)) {
                    JOptionPane.showMessageDialog(frame,
                            "All fields are required",
                            "Validation Error",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                double cgpa = Double.parseDouble(cgpaStr);
                if (!ValidationUtil.isValidCGPA(cgpa)) {
                    JOptionPane.showMessageDialog(frame,
                            "CGPA must be between 0.0 and 10.0",
                            "Validation Error",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int arrears = Integer.parseInt(arrStr);
                if (arrears < 0) {
                    JOptionPane.showMessageDialog(frame,
                            "Arrears cannot be negative",
                            "Validation Error",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                Company c = new Company(name, cgpa, arrears, skills);
                CompanyDAO.addCompany(c);

                JOptionPane.showMessageDialog(frame,
                        "Company added successfully",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);

                tName.setText("");
                tCgpa.setText("");
                tSkills.setText("");
                tArr.setText("");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame,
                        "CGPA and Arrears must be valid numbers",
                        "Input Error",
                        JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                System.err.println("Error adding company: " + ex.getMessage());
                JOptionPane.showMessageDialog(frame,
                        "An error occurred while adding the company. Please try again.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

            backBtn.addActionListener(e -> {
                frame.dispose();
                AdminMenuUI.main(null);
            });

        frame.setVisible(true);
    }
}

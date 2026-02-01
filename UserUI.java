import java.util.ArrayList;
import javax.swing.*;

public class UserUI {

    public static void main(String[] args) {

        JFrame frame = new JFrame("User - Check Eligibility");
        frame.setSize(400, 420);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel l1 = new JLabel("Name:");
        l1.setBounds(30, 30, 120, 25);
        JTextField tName = new JTextField();
        tName.setBounds(160, 30, 180, 25);

        JLabel l2 = new JLabel("CGPA:");
        l2.setBounds(30, 70, 120, 25);
        JTextField tCgpa = new JTextField();
        tCgpa.setBounds(160, 70, 180, 25);

        JLabel l3 = new JLabel("Arrears:");
        l3.setBounds(30, 110, 120, 25);
        JTextField tArr = new JTextField();
        tArr.setBounds(160, 110, 180, 25);

        JLabel l4 = new JLabel("Skills:");
        l4.setBounds(30, 150, 120, 25);
        JTextField tSkills = new JTextField();
        tSkills.setBounds(160, 150, 180, 25);

        JLabel l5 = new JLabel("Contact:");
        l5.setBounds(30, 190, 120, 25);
        JTextField tContact = new JTextField();
        tContact.setBounds(160, 190, 180, 25);

        JButton btnCheck = new JButton("Check Eligibility");
        btnCheck.setBounds(110, 260, 160, 35);

        JButton btnBack = new JButton("Back");
        btnBack.setBounds(150, 310, 80, 30);

        frame.add(l1); frame.add(tName);
        frame.add(l2); frame.add(tCgpa);
        frame.add(l3); frame.add(tArr);
        frame.add(l4); frame.add(tSkills);
        frame.add(l5); frame.add(tContact);
        frame.add(btnCheck);
        frame.add(btnBack);

        btnCheck.addActionListener(e -> {
            try {
                String name = tName.getText().trim();
                String cgpaStr = tCgpa.getText().trim();
                String arrStr = tArr.getText().trim();
                String skills = tSkills.getText().trim();
                String contact = tContact.getText().trim();

                if (name.isEmpty() || cgpaStr.isEmpty() ||
                    arrStr.isEmpty() || skills.isEmpty() ||
                    contact.isEmpty()) {

                    JOptionPane.showMessageDialog(frame,
                            "All fields are required");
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
                if (!ValidationUtil.isValidPhone(contact) && !ValidationUtil.isValidEmail(contact)) {
                    JOptionPane.showMessageDialog(frame,
                            "Contact must be a valid 10-digit phone number or email address",
                            "Validation Error",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                Student s = new Student(name, cgpa, arrears, skills, contact);
                StudentDAO.saveStudent(s);

                ArrayList<Company> companies = CompanyDAO.getAllCompanies();
                StringBuilder eligible = new StringBuilder();

                for (Company c : companies) {
                    if (s.cgpa < c.minCgpa || s.arrears > c.minArrears)
                        continue;

                    if (c.requiredSkills == null || c.requiredSkills.isEmpty())
                        continue;

                    String[] companySkills = c.requiredSkills.toLowerCase().split("\\s+");
                    String studentSkills = s.skills.toLowerCase();

                    ArrayList<String> missingSkills = new ArrayList<>();
                    boolean hasAtLeastOneSkill = false;

                    for (String skill : companySkills) {
                        if (studentSkills.contains(skill)) {
                            hasAtLeastOneSkill = true;
                        } else {
                            missingSkills.add(skill);
                        }
                    }

                    if (!hasAtLeastOneSkill)
                        continue;

                    if (missingSkills.isEmpty()) {
                        eligible.append("->").append(c.companyName).append("\n");
                    } else {
                        eligible.append("In ")
                                .append(c.companyName)
                                .append(" - Learn ")
                                .append(String.join(", ", missingSkills))
                                .append(" to become eligible\n");
                    }
                }

                        if (eligible.length() > 0) {
                            JOptionPane.showMessageDialog(frame,
                                    "Eligible Companies:\n" + eligible);
                        } else {
                            JOptionPane.showMessageDialog(frame,
                                    "Not eligible for any company");
                        }

                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(frame,
                                "CGPA and Arrears must be valid numbers",
                                "Input Error",
                                JOptionPane.ERROR_MESSAGE);
                    } catch (Exception ex) {
                        System.err.println("Error checking eligibility: " + ex.getMessage());
                        JOptionPane.showMessageDialog(frame,
                                "An error occurred while checking eligibility. Please try again.",
                                "Error",
                                JOptionPane.ERROR_MESSAGE);
                    }
                });

                btnBack.addActionListener(e -> {
                    frame.dispose();
                    HomeUI.main(null);
             });

          frame.setVisible(true);
    }
}

import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ManageCompanyUI {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Manage Company");
        frame.setSize(660, 380);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        String[] columns = {
                "ID", "Company Name", "Min CGPA", "Min Arrears", "Required Skills"
        };

        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20, 20, 600, 220);

        JLabel cgpaLbl = new JLabel("Min CGPA:");
        cgpaLbl.setBounds(40, 255, 80, 25);
        JTextField cgpaTxt = new JTextField();
        cgpaTxt.setBounds(120, 255, 80, 25);

        JLabel arrLbl = new JLabel("Min Arrears:");
        arrLbl.setBounds(220, 255, 90, 25);
        JTextField arrTxt = new JTextField();
        arrTxt.setBounds(310, 255, 80, 25);

        JLabel skillLbl = new JLabel("Skills:");
        skillLbl.setBounds(410, 255, 60, 25);
        JTextField skillTxt = new JTextField();
        skillTxt.setBounds(470, 255, 150, 25);

        frame.add(cgpaLbl);
        frame.add(cgpaTxt);
        frame.add(arrLbl);
        frame.add(arrTxt);
        frame.add(skillLbl);
        frame.add(skillTxt);
        frame.add(sp);

        // Load companies
        ArrayList<Company> companies = CompanyDAO.getAllCompanies();
        for (Company c : companies) {
            model.addRow(new Object[]{
                    c.companyId,
                    c.companyName,
                    c.minCgpa,
                    c.minArrears,
                    c.requiredSkills
            });
        }

        JButton deleteBtn = new JButton("Delete Company");
        deleteBtn.setBounds(260, 300, 150, 30);

        JButton updateBtn = new JButton("Update");
        updateBtn.setBounds(120, 300, 120, 30);

        JButton backBtn = new JButton("Back");
        backBtn.setBounds(430, 300, 100, 30);

        frame.add(deleteBtn);
        frame.add(updateBtn);
        frame.add(backBtn);

        table.getSelectionModel().addListSelectionListener(e -> {
    int row = table.getSelectedRow();
    if (row != -1) {
        cgpaTxt.setText(model.getValueAt(row, 2).toString());
        arrTxt.setText(model.getValueAt(row, 3).toString());
        skillTxt.setText(model.getValueAt(row, 4).toString());
    }
});


        // DELETE action
        deleteBtn.addActionListener(e -> {

            int row = table.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(frame,
                        "Please select a company");
                return;
            }

            int companyId = (int) model.getValueAt(row, 0);

           int confirm = JOptionPane.showConfirmDialog(
        frame,
        "Are you sure you want to delete this company?",
        "Confirm Delete",
        JOptionPane.YES_NO_OPTION
);

if (confirm == JOptionPane.YES_OPTION) {
    CompanyDAO.deleteCompany(companyId);
    model.removeRow(row);

    JOptionPane.showMessageDialog(frame,
            "Company deleted successfully");
}

        });

        updateBtn.addActionListener(e -> {

    int row = table.getSelectedRow();
    if (row == -1) {
        JOptionPane.showMessageDialog(frame, "Select a company first");
        return;
    }

    try {
        int companyId = (int) model.getValueAt(row, 0);
        String cgpaStr = cgpaTxt.getText().trim();
        String arrStr = arrTxt.getText().trim();
        String skills = skillTxt.getText().trim();

        if (!ValidationUtil.isNotEmpty(cgpaStr) || !ValidationUtil.isNotEmpty(arrStr) ||
            !ValidationUtil.isNotEmpty(skills)) {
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

        Company c = new Company(companyId,
                model.getValueAt(row, 1).toString(),
                cgpa, arrears, skills);

        CompanyDAO.updateCompany(c);

        model.setValueAt(cgpa, row, 2);
        model.setValueAt(arrears, row, 3);
        model.setValueAt(skills, row, 4);

        JOptionPane.showMessageDialog(frame,
                "Company updated successfully",
                "Success",
                JOptionPane.INFORMATION_MESSAGE);

    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(frame,
                "CGPA and Arrears must be valid numbers",
                "Input Error",
                JOptionPane.ERROR_MESSAGE);
    } catch (Exception ex) {
        System.err.println("Error updating company: " + ex.getMessage());
        JOptionPane.showMessageDialog(frame,
                "An error occurred while updating the company. Please try again.",
                "Error",
                JOptionPane.ERROR_MESSAGE);
    }
});


        // BACK action
        backBtn.addActionListener(e -> {
            frame.dispose();
            AdminMenuUI.main(null);
        });

        frame.setVisible(true);
    }
}

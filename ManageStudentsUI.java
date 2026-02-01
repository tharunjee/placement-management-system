import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ManageStudentsUI {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Manage Students");
        frame.setSize(700, 400);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        String[] columns = {
                "ID", "Name", "CGPA", "Arrears", "Skills", "Contact"
        };

        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20, 20, 650, 250);
        frame.add(sp);

        // Load students
        ArrayList<Student> students = StudentDAO.getAllStudents();
        for (Student s : students) {
            model.addRow(new Object[]{
                    s.studentId,
                    s.name,
                    s.cgpa,
                    s.arrears,
                    s.skills,
                    s.contact
            });
        }

        JButton deleteBtn = new JButton("Delete Student");
        deleteBtn.setBounds(200, 290, 150, 30);

        JButton backBtn = new JButton("Back");
        backBtn.setBounds(380, 290, 100, 30);

        frame.add(deleteBtn);
        frame.add(backBtn);

        // DELETE action
        deleteBtn.addActionListener(e -> {

            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(frame,
                        "Please select a student");
                return;
            }

            int studentId = (int) model.getValueAt(row, 0);

           int confirm = JOptionPane.showConfirmDialog(
        frame,
        "Are you sure you want to delete this student?",
        "Confirm Delete",
        JOptionPane.YES_NO_OPTION
);

if (confirm == JOptionPane.YES_OPTION) {
    StudentDAO.deleteStudent(studentId);
    model.removeRow(row);

    JOptionPane.showMessageDialog(frame,
            "Student deleted successfully");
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

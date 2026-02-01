import javax.swing.*;

public class AdminMenuUI {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Admin Control Panel");
        frame.setSize(350, 300);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel title = new JLabel("ADMIN MENU");
        title.setBounds(120, 20, 120, 25);
        frame.add(title);

        JButton addCompanyBtn = new JButton("Add Company");
        addCompanyBtn.setBounds(90, 60, 170, 30);
        frame.add(addCompanyBtn);

        JButton manageCompanyBtn = new JButton("Update / Delete Company");
        manageCompanyBtn.setBounds(90, 100, 170, 30);
        frame.add(manageCompanyBtn);

        JButton manageStudentsBtn = new JButton("Manage Students");
        manageStudentsBtn.setBounds(90, 140, 170, 30);
        frame.add(manageStudentsBtn);

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setBounds(110, 190, 120, 30);
        frame.add(logoutBtn);

        addCompanyBtn.addActionListener(e -> {
            frame.dispose();
            AdminDashboardUI.main(null);
        });

        manageCompanyBtn.addActionListener(e -> {
            frame.dispose();
            ManageCompanyUI.main(null);
        });

        manageStudentsBtn.addActionListener(e -> {
            frame.dispose();
            ManageStudentsUI.main(null);
        });

        logoutBtn.addActionListener(e -> {
            frame.dispose();
            HomeUI.main(null);
        });

        frame.setVisible(true);
    }
}

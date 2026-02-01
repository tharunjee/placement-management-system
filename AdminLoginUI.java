import javax.swing.*;

public class AdminLoginUI {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Admin Login");
        frame.setSize(350, 250);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel l1 = new JLabel("Username:");
        l1.setBounds(30, 40, 80, 25);
        JTextField tUser = new JTextField();
        tUser.setBounds(120, 40, 150, 25);

        JLabel l2 = new JLabel("Password:");
        l2.setBounds(30, 80, 80, 25);
        JPasswordField tPass = new JPasswordField();
        tPass.setBounds(120, 80, 150, 25);

        JButton btn = new JButton("Login");
        btn.setBounds(120, 130, 80, 30);

        frame.add(l1);
        frame.add(tUser);
        frame.add(l2);
        frame.add(tPass);
        frame.add(btn);

        btn.addActionListener(e -> {
            String username = tUser.getText().trim();
            String password = new String(tPass.getPassword());

            if (!ValidationUtil.isNotEmpty(username) || !ValidationUtil.isNotEmpty(password)) {
                JOptionPane.showMessageDialog(frame,
                        "Username and password are required",
                        "Validation Error",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            boolean valid = AdminDAO.validateAdmin(username, password);

            if (valid) {
                JOptionPane.showMessageDialog(frame,
                        "Login Successful",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);

                frame.dispose();
                AdminMenuUI.main(null);

            } else {
                JOptionPane.showMessageDialog(frame,
                        "Invalid Username or Password",
                        "Login Failed",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        frame.setVisible(true);
    }
}

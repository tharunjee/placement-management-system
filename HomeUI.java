import javax.swing.*;

public class HomeUI {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Placement System - Home");
        frame.setSize(350, 250);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel title = new JLabel("Login As");
        title.setBounds(140, 30, 100, 25);

        JButton adminBtn = new JButton("Admin Login");
        adminBtn.setBounds(100, 80, 150, 30);

        JButton userBtn = new JButton("User Login");
        userBtn.setBounds(100, 130, 150, 30);

        frame.add(title);
        frame.add(adminBtn);
        frame.add(userBtn);

        adminBtn.addActionListener(e -> {
            frame.dispose();
            AdminLoginUI.main(null);
        });

        userBtn.addActionListener(e -> {
          frame.dispose();
          UserUI.main(null);
        });


        frame.setVisible(true);
    }
}

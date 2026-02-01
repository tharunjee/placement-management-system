import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class AdminDAO {

    public static boolean validateAdmin(String username, String password) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 "SELECT * FROM admin WHERE username=?"
             )) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String storedPassword = rs.getString("password");
                    if (storedPassword != null && storedPassword.length() == 64) {
                        return PasswordUtil.verifyPassword(password, storedPassword);
                    } else {
                        return password.equals(storedPassword);
                    }
                }
            }

        } catch (SQLException e) {
            System.err.println("Database error during admin validation: " + e.getMessage());
            JOptionPane.showMessageDialog(null,
                "Database connection error. Please check your database connection.",
                "Database Error",
                JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            System.err.println("Unexpected error during admin validation: " + e.getMessage());
            e.printStackTrace();
        }

        return false;
    }
}

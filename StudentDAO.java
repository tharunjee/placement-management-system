import java.sql.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class StudentDAO {

    public static void saveStudent(Student s) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 "INSERT INTO student (name, cgpa, arrears, skills, contact) " +
                 "VALUES (?, ?, ?, ?, ?)"
             )) {

            ps.setString(1, s.name);
            ps.setDouble(2, s.cgpa);
            ps.setInt(3, s.arrears);
            ps.setString(4, s.skills);
            ps.setString(5, s.contact);

            ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Database error saving student: " + e.getMessage());
            JOptionPane.showMessageDialog(null,
                "Error saving student data. Please try again.",
                "Database Error",
                JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            System.err.println("Unexpected error saving student: " + e.getMessage());
            e.printStackTrace();
        }
    }
    public static ArrayList<Student> getAllStudents() {
        ArrayList<Student> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM student")) {

            while (rs.next()) {
                Student s = new Student(
                        rs.getInt("student_id"),
                        rs.getString("name"),
                        rs.getDouble("cgpa"),
                        rs.getInt("arrears"),
                        rs.getString("skills"),
                        rs.getString("contact")
                );
                list.add(s);
            }

        } catch (SQLException e) {
            System.err.println("Database error fetching students: " + e.getMessage());
            JOptionPane.showMessageDialog(null,
                "Error loading student data. Please check your database connection.",
                "Database Error",
                JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            System.err.println("Unexpected error fetching students: " + e.getMessage());
            e.printStackTrace();
        }

        return list;
    }

    public static void deleteStudent(int studentId) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 "DELETE FROM student WHERE student_id = ?"
             )) {

            ps.setInt(1, studentId);
            ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Database error deleting student: " + e.getMessage());
            JOptionPane.showMessageDialog(null,
                "Error deleting student. Please try again.",
                "Database Error",
                JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            System.err.println("Unexpected error deleting student: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

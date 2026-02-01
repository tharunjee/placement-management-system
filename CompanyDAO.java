import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class CompanyDAO {

    public static void addCompany(Company c) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 "INSERT INTO company (company_name, min_cgpa, min_arrears, required_skills) " +
                 "VALUES (?, ?, ?, ?)"
             )) {

            ps.setString(1, c.companyName);
            ps.setDouble(2, c.minCgpa);
            ps.setInt(3, c.minArrears);
            ps.setString(4, c.requiredSkills);

            ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Database error adding company: " + e.getMessage());
            JOptionPane.showMessageDialog(null,
                "Error adding company. Please try again.",
                "Database Error",
                JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            System.err.println("Unexpected error adding company: " + e.getMessage());
            e.printStackTrace();
        }
    }
    public static ArrayList<Company> getAllCompanies() {
        ArrayList<Company> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM company")) {

            while (rs.next()) {
                Company c = new Company(
                        rs.getInt("company_id"),
                        rs.getString("company_name"),
                        rs.getDouble("min_cgpa"),
                        rs.getInt("min_arrears"),
                        rs.getString("required_skills")
                );
                list.add(c);
            }

        } catch (SQLException e) {
            System.err.println("Database error fetching companies: " + e.getMessage());
            JOptionPane.showMessageDialog(null,
                "Error loading company data. Please check your database connection.",
                "Database Error",
                JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            System.err.println("Unexpected error fetching companies: " + e.getMessage());
            e.printStackTrace();
        }

        return list;
    }

    public static void deleteCompany(int companyId) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 "DELETE FROM company WHERE company_id = ?"
             )) {

            ps.setInt(1, companyId);
            ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Database error deleting company: " + e.getMessage());
            JOptionPane.showMessageDialog(null,
                "Error deleting company. Please try again.",
                "Database Error",
                JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            System.err.println("Unexpected error deleting company: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void updateCompany(Company c) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 "UPDATE company SET min_cgpa=?, min_arrears=?, required_skills=? WHERE company_id=?"
             )) {

            ps.setDouble(1, c.minCgpa);
            ps.setInt(2, c.minArrears);
            ps.setString(3, c.requiredSkills);
            ps.setInt(4, c.companyId);

            ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Database error updating company: " + e.getMessage());
            JOptionPane.showMessageDialog(null,
                "Error updating company. Please try again.",
                "Database Error",
                JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            System.err.println("Unexpected error updating company: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

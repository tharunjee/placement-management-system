import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {

    private static Properties props = new Properties();

    static {
        InputStream is = DBConnection.class.getResourceAsStream("/db.properties");
        if (is == null) {
            is = DBConnection.class.getClassLoader().getResourceAsStream("db.properties");
        }
        if (is == null) {
            try {
                java.io.FileInputStream fis = new java.io.FileInputStream("db.properties");
                is = fis;
            } catch (Exception e) {
            }
        }
        
        if (is != null) {
            try (InputStream inputStream = is) {
                props.load(inputStream);
            } catch (Exception e) {
                System.err.println("Error loading db.properties: " + e.getMessage());
            }
        }
        
        if (props.getProperty("db.url") == null) {
            props.setProperty("db.url", "jdbc:mysql://localhost:3306/placementdb");
            props.setProperty("db.username", "root");
            props.setProperty("db.password", "Tharunjee@123");
        }
    }

    public static Connection getConnection() throws SQLException {
        String url = props.getProperty("db.url");
        String user = props.getProperty("db.username");
        String password = props.getProperty("db.password");
        return DriverManager.getConnection(url, user, password);
    }
}

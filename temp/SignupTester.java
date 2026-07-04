import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class SignupTester {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/tapforfood";
        String user = "root";
        String pass = "Yashika@2203";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(url, user, pass)) {
                System.out.println("Connected");
                String sql = "INSERT INTO users(full_name, email, password_hash, phone_number) VALUES(?,?,?,?)";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, "Tester");
                    ps.setString(2, "tester+unique@example.com");
                    ps.setString(3, "testpass");
                    ps.setString(4, "1234567890");
                    int rows = ps.executeUpdate();
                    System.out.println("Inserted rows=" + rows);
                }
            }
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("SQL Exception: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

package database;
import java.sql.*;

public class DBConnection {
    private static Connection conn;

    public static Connection getConnection() {
        if (conn == null) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/lab_maintenance",
                    "root",
                    "yourpassword"  // 🔒 change to your MySQL password
                );
                System.out.println("✅ Database connected!");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return conn;
    }

    public static void insertRequest(String name, String issue) {
        try {
            String sql = "INSERT INTO requests (name, issue) VALUES (?, ?)";
            PreparedStatement ps = getConnection().prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, issue);
            ps.executeUpdate();
            System.out.println("Request saved to database!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
package se.iths.joakim.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MainDelete {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/my_database";
        String user = "appuser";
        String password = "password123";

        String sql = "DELETE FROM person WHERE person_id = ?";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, 18);

            int rowsDeleted = pstmt.executeUpdate();
            System.out.println("Antal rader borttagna: " + rowsDeleted);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

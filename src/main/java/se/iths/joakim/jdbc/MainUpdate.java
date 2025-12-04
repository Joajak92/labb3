package se.iths.joakim.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MainUpdate {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/my_database";
        String user = "appuser";
        String password = "password123";

        String sql = "UPDATE person SET first_name = ? WHERE person_id = ?";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "Jocke");
            pstmt.setInt(2, 6);

            int rowsUpdated = pstmt.executeUpdate();
            System.out.println("Antal rader uppdaterade: " + rowsUpdated);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

package se.iths.joakim.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MainInsert {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/my_database";
        String user = "appuser";
        String password = "password123";

        String sql = "INSERT INTO person (first_name, last_name, dob, income) VALUES (?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "Johannes");
            pstmt.setString(2, "Henriksson");
            pstmt.setDate(3, java.sql.Date.valueOf("1958-08-11"));
            pstmt.setDouble(4, 63000);

            int rowsInserted = pstmt.executeUpdate();
            System.out.println("Antal rader infogade: " + rowsInserted);
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

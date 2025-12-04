package se.iths.joakim.jdbc;

import java.sql.*;

public class MainSelect {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/my_database";
        String user = "appuser";
        String password = "password123";

        String sql = "SELECT * FROM person WHERE income > ? AND dob > ?";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setDouble(1, 34000);
            pstmt.setDate(2, java.sql.Date.valueOf("1983-11-21"));

            try (ResultSet rs = pstmt.executeQuery()) {

                while (rs.next()) {
                    int id = rs.getInt("person_id");
                    String first = rs.getString("first_name");
                    String last = rs.getString("last_name");
                    java.sql.Date dob = rs.getDate("dob");
                    double income = rs.getDouble("income");

                    System.out.println(id + " - " + first + " " + last + " - " + dob + " - " + income);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

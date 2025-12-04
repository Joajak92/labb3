package se.iths.joakim.jdbc.dao;

import se.iths.joakim.jdbc.config.DatabaseUtil;
import se.iths.joakim.jdbc.model.Person;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PersonDAOImpl implements PersonDAO {

    @Override
    public List<Person> findAll() {
        List<Person> persons = new ArrayList<>();
        DatabaseUtil db = DatabaseUtil.getInstance();

        String sql = "SELECT * FROM person";

        try (Connection conn = db.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    int id = rs.getInt("person_id");
                    String first = rs.getString("first_name");
                    String last = rs.getString("last_name");
                    java.sql.Date dob = rs.getDate("dob");
                    double income = rs.getDouble("income");

                    Person person = new Person(id, first, last, dob, income);
                    persons.add(person);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return persons;
    }

    @Override
    public Person findById(Integer id) {
        DatabaseUtil db = DatabaseUtil.getInstance();

        String sql = "SELECT * FROM person WHERE person_id = ?";

        try (Connection conn = db.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    String first = rs.getString("first_name");
                    String last = rs.getString("last_name");
                    java.sql.Date dob = rs.getDate("dob");
                    double income = rs.getDouble("income");

                    Person person = new Person(id, first, last, dob, income);
                    return person;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public void insert(Person person) {
        DatabaseUtil db = DatabaseUtil.getInstance();

        String sql = "INSERT INTO person (first_name, last_name, dob, income) VALUES (?, ?, ?, ?)";

        try (Connection conn = db.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, person.getFirstName());
            pstmt.setString(2, person.getLastName());
            pstmt.setDate(3, person.getDob());
            pstmt.setDouble(4, person.getIncome());

            int rowsInserted = pstmt.executeUpdate();
            System.out.println("Antal rader infogade: " + rowsInserted);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(Person person) {
        DatabaseUtil db = DatabaseUtil.getInstance();
        String sql = "UPDATE person SET first_name = ? WHERE person_id = ?";

        try (Connection conn = db.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, person.getFirstName());
            pstmt.setInt(2, person.getPersonId());

            int rowsUpdated = pstmt.executeUpdate();
            System.out.println("Antal rader uppdaterade: " + rowsUpdated);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(Integer id) {
        DatabaseUtil db = DatabaseUtil.getInstance();
        String sql = "DELETE FROM person WHERE person_id = ?";

        try (Connection conn = db.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            int rowsDeleted = pstmt.executeUpdate();
            System.out.println("Antal rader borttagna: " + rowsDeleted);

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }
}

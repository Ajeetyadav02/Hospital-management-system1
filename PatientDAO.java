package dao;
import model.Patient;
import utils.DBConnection;
import java.sql.*;
import java.util.*;
public class PatientDAO {
    public List<Patient> getAll() {
        List<Patient> list = new ArrayList<>();
        String sql = "SELECT id,name,age,gender,address FROM patients";
        try (Connection c = DBConnection.getConnection();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Patient(rs.getInt("id"), rs.getString("name"), rs.getInt("age"), rs.getString("gender"), rs.getString("address")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
    public boolean add(Patient p) {
        String sql = "INSERT INTO patients(name,age,gender,address) VALUES(?,?,?,?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, p.getName()); ps.setInt(2, p.getAge()); ps.setString(3, p.getGender()); ps.setString(4, p.getAddress());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }
    public boolean update(Patient p) {
        String sql = "UPDATE patients SET name=?, age=?, gender=?, address=? WHERE id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, p.getName()); ps.setInt(2, p.getAge()); ps.setString(3, p.getGender()); ps.setString(4, p.getAddress()); ps.setInt(5, p.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }
    public boolean delete(int id) {
        String sql = "DELETE FROM patients WHERE id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }
}

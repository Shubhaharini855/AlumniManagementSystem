package package1.com;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class AlumniDAO {

    public boolean addAlumni(Alumni a) {
        String sql = "INSERT INTO alumni (id, name, email, batch) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, a.getId());
            pst.setString(2, a.getName());
            pst.setString(3, a.getEmail());
            pst.setString(4, a.getBatch());
            int rows = pst.executeUpdate();
            return rows == 1;
        } catch (SQLIntegrityConstraintViolationException ex) {
            System.out.println("Error: Duplicate ID or email already exists.");
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Alumni> getAllAlumni() {
        List<Alumni> list = new ArrayList<>();
        String sql = "SELECT id, name, email, batch FROM alumni";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Alumni(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("batch")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public Alumni getAlumniById(int id) {
        String sql = "SELECT id, name, email, batch FROM alumni WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, id);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    return new Alumni(rs.getInt("id"), rs.getString("name"),
                                      rs.getString("email"), rs.getString("batch"));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean updateAlumni(Alumni a) {
        String sql = "UPDATE alumni SET name = ?, email = ?, batch = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, a.getName());
            pst.setString(2, a.getEmail());
            pst.setString(3, a.getBatch());
            pst.setInt(4, a.getId());
            int rows = pst.executeUpdate();
            return rows == 1;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteAlumni(int id) {
        String sql = "DELETE FROM alumni WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, id);
            int rows = pst.executeUpdate();
            return rows == 1;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Optional search by name
    public List<Alumni> searchByName(String namePattern) {
        List<Alumni> list = new ArrayList<>();
        String sql = "SELECT id, name, email, batch FROM alumni WHERE name LIKE ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, "%" + namePattern + "%");
            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    list.add(new Alumni(rs.getInt("id"), rs.getString("name"),
                                        rs.getString("email"), rs.getString("batch")));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}

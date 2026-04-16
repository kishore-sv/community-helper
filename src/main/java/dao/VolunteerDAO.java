package dao;

import model.Volunteer;
import util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VolunteerDAO {
    public boolean addVolunteer(int requestId, int userId) {
        String query = "INSERT IGNORE INTO volunteers (request_id, user_id) VALUES (?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, requestId);
            ps.setInt(2, userId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    public List<Volunteer> getVolunteersByRequest(int requestId) {
        List<Volunteer> list = new ArrayList<>();
        String query = "SELECT v.*, u.name as user_name FROM volunteers v JOIN users u ON v.user_id = u.id WHERE v.request_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, requestId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Volunteer v = new Volunteer();
                v.setId(rs.getInt("id"));
                v.setUserName(rs.getString("user_name"));
                list.add(v);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
}

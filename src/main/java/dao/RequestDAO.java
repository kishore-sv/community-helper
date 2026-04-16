package dao;

import model.HelpRequest;
import util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RequestDAO {
    public boolean createRequest(HelpRequest request) {
        String query = "INSERT INTO help_requests (user_id, title, description, location, emergency_type) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, request.getUserId());
            ps.setString(2, request.getTitle());
            ps.setString(3, request.getDescription());
            ps.setString(4, request.getLocation());
            ps.setString(5, request.getEmergencyType());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    public List<HelpRequest> getAllRequests(String location, String type) {
        List<HelpRequest> list = new ArrayList<>();
        StringBuilder query = new StringBuilder("SELECT r.*, u.name as user_name, (SELECT COUNT(*) FROM volunteers v WHERE v.request_id = r.id) as volunteers FROM help_requests r JOIN users u ON r.user_id = u.id WHERE 1=1");
        
        if (location != null && !location.isEmpty()) query.append(" AND location LIKE ?");
        if (type != null && !type.isEmpty()) query.append(" AND emergency_type = ?");
        query.append(" ORDER BY created_at DESC");

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query.toString())) {
            int paramIndex = 1;
            if (location != null && !location.isEmpty()) ps.setString(paramIndex++, "%" + location + "%");
            if (type != null && !type.isEmpty()) ps.setString(paramIndex++, type);
            
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                HelpRequest r = new HelpRequest();
                r.setId(rs.getInt("id"));
                r.setUserId(rs.getInt("user_id"));
                r.setUserName(rs.getString("user_name"));
                r.setTitle(rs.getString("title"));
                r.setDescription(rs.getString("description"));
                r.setLocation(rs.getString("location"));
                r.setEmergencyType(rs.getString("emergency_type"));
                r.setStatus(rs.getString("status"));
                r.setCreatedAt(rs.getTimestamp("created_at"));
                r.setVolunteerCount(rs.getInt("volunteers"));
                list.add(r);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public boolean updateStatus(int requestId, int userId, String status) {
        String query = "UPDATE help_requests SET status = ? WHERE id = ? AND user_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, status);
            ps.setInt(2, requestId);
            ps.setInt(3, userId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }
}

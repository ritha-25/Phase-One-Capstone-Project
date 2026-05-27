package Lab2.dao;

import Lab2.database.Connect;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProcessedRequestDAO implements DAO<String> {

    @Override
    public boolean create(String ref) {
        String sql = "INSERT INTO processed_requests(reference_id, processed_at) VALUES (?, ?)";

        try (Connection conn = Connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, ref);
            ps.setTimestamp(2, new Timestamp(System.currentTimeMillis()));

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Processed request failed: " + e.getMessage());
            return false;
        }
    }

    public boolean exists(String ref) {
        String sql = "SELECT 1 FROM processed_requests WHERE reference_id=?";

        try (Connection conn = Connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, ref);
            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (SQLException e) {
            return false;
        }
    }

    @Override
    public String getById(String id) {
        return null;
    }

    @Override
    public List<String> getAll() {
        return new ArrayList<>();
    }

    @Override
    public boolean update(String ref) {
        return false;
    }

    @Override
    public boolean delete(String id) {
        return false;
    }
}
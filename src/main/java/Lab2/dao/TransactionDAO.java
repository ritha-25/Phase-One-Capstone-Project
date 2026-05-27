package Lab2.dao;

import Lab1.model.Transaction;
import Lab2.database.Connect;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAO implements DAO<Transaction> {

    @Override
    public boolean create(Transaction t) {
        String sql = "INSERT INTO transactions(id, reference_id, amount, transaction_type, status, created_at) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = Connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, t.getTransactionId());
            ps.setString(2, t.getReferenceId());
            ps.setDouble(3, t.getAmount());
            ps.setString(4, t.getTransactionType());
            ps.setString(5, "SUCCESS");
            ps.setTimestamp(6, Timestamp.valueOf(t.getTimestamp()));

            int rows = ps.executeUpdate();
            if (rows > 0) System.out.println(" Transaction saved: " + t.getReferenceId());
            return rows > 0;

        } catch (SQLException e) {
            System.out.println(" Transaction save failed: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Transaction getById(String id) {
        String sql = "SELECT * FROM transactions WHERE id=?";
        try (Connection conn = Connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Transaction(
                        rs.getString("id"),
                        rs.getString("reference_id"),
                        rs.getDouble("amount"),
                        rs.getString("transaction_type")
                );
            }
        } catch (SQLException e) {
            System.out.println(" Transaction fetch failed: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Transaction> getAll() {
        List<Transaction> list = new ArrayList<>();
        String sql = "SELECT * FROM transactions ORDER BY created_at DESC";
        try (Connection conn = Connect.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Transaction(
                        rs.getString("id"),
                        rs.getString("reference_id"),
                        rs.getDouble("amount"),
                        rs.getString("transaction_type")
                ));
            }
        } catch (SQLException e) {
            System.out.println(" Transaction load failed: " + e.getMessage());
        }
        return list;
    }

    public List<Transaction> getByAccountId(String accountId) {
        List<Transaction> list = new ArrayList<>();
        String sql = "SELECT * FROM transactions WHERE sender_account_id=? OR receiver_account_id=? ORDER BY created_at DESC";
        try (Connection conn = Connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, accountId);
            ps.setString(2, accountId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Transaction(
                        rs.getString("id"),
                        rs.getString("reference_id"),
                        rs.getDouble("amount"),
                        rs.getString("transaction_type")
                ));
            }
        } catch (SQLException e) {
            System.out.println("  Transaction retreive failed: " + e.getMessage());
        }
        return list;
    }

    @Override
    public boolean update(Transaction t) { return false; }

    @Override
    public boolean delete(String id) { return false; }
}

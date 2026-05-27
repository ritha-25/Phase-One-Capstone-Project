package Lab2.dao;

import Lab1.model.*;
import Lab2.database.Connect;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AccountDAO implements DAO<Account> {

    @Override
    public boolean create(Account a) {
        String sql = "INSERT INTO accounts(id, customer_id, account_type, balance) VALUES (?, ?, ?, ?)";
        try (Connection conn = Connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, a.getId());
            ps.setString(2, a.getCustomerId());
            ps.setString(3, a.getAccountType());
            ps.setDouble(4, a.getBalance());

            int rows = ps.executeUpdate();
            if (rows > 0) System.out.println("  Account saved: " + a.getId());
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("  Account insert failed: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Account getById(String id) {
        String sql = "SELECT * FROM accounts WHERE id=?";
        try (Connection conn = Connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String type = rs.getString("account_type");
                if ("SAVINGS".equals(type)) {
                    return new SavingAccount(rs.getString("id"), rs.getString("customer_id"), rs.getDouble("balance"));
                } else {
                    return new WalletAccount(rs.getString("id"), rs.getString("customer_id"), rs.getDouble("balance"), "");
                }
            }
        } catch (SQLException e) {
            System.out.println("  Account retrive failed: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Account> getAll() {
        List<Account> list = new ArrayList<>();
        String sql = "SELECT * FROM accounts";
        try (Connection conn = Connect.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                String type = rs.getString("account_type");
                if ("SAVINGS".equals(type)) {
                    list.add(new SavingAccount(rs.getString("id"), rs.getString("customer_id"), rs.getDouble("balance")));
                } else {
                    list.add(new WalletAccount(rs.getString("id"), rs.getString("customer_id"), rs.getDouble("balance"), ""));
                }
            }
        } catch (SQLException e) {
            System.out.println("  Account load failed: " + e.getMessage());
        }
        return list;
    }

    @Override
    public boolean update(Account a) {
        String sql = "UPDATE accounts SET balance=? WHERE id=?";
        try (Connection conn = Connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, a.getBalance());
            ps.setString(2, a.getId());
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("   Account update failed: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean delete(String id) {
        String sql = "DELETE FROM accounts WHERE id=?";
        try (Connection conn = Connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("  Account delete failed: " + e.getMessage());
            return false;
        }
    }
}

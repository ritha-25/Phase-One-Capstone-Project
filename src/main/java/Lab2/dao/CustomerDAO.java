package Lab2.dao;

import Lab1.model.Customer;
import Lab2.database.Connect;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAO implements DAO<Customer> {

    @Override
    public boolean create(Customer c) {
        String sql = "INSERT INTO customers(id, full_name, email, phone_number, address, age, pin) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = Connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getId());
            ps.setString(2, c.getName());
            ps.setString(3, c.getEmail());
            ps.setString(4, c.getPhone());
            ps.setString(5, c.getAddress());
            ps.setInt(6, c.getAge());
            ps.setString(7, c.getPin());

            int rows = ps.executeUpdate();
            if (rows > 0) System.out.println(" Customer saved: " + c.getName());
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("  Customer insert failed: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Customer getById(String id) {
        String sql = "SELECT * FROM customers WHERE id = ?";
        try (Connection conn = Connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Customer(
                        rs.getString("id"),
                        rs.getString("full_name"),
                        rs.getString("address"),
                        rs.getString("phone_number"),
                        rs.getInt("age"),
                        rs.getString("pin"),
                        rs.getString("email")
                );
            }
        } catch (SQLException e) {
            System.out.println(" Customer fetch failed: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Customer> getAll() {
        List<Customer> list = new ArrayList<>();
        String sql = "SELECT * FROM customers";
        try (Connection conn = Connect.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Customer(
                        rs.getString("id"),
                        rs.getString("full_name"),
                        rs.getString("address"),
                        rs.getString("phone_number"),
                        rs.getInt("age"),
                        rs.getString("pin"),
                        rs.getString("email")
                ));
            }
        } catch (SQLException e) {
            System.out.println(" Load customers failed: " + e.getMessage());
        }
        return list;
    }

    @Override
    public boolean update(Customer c) {
        String sql = "UPDATE customers SET full_name=?, email=?, phone_number=?, address=?, age=?, pin=? WHERE id=?";
        try (Connection conn = Connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getName());
            ps.setString(2, c.getEmail());
            ps.setString(3, c.getPhone());
            ps.setString(4, c.getAddress());
            ps.setInt(5, c.getAge());
            ps.setString(6, c.getPin());
            ps.setString(7, c.getId());
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(" Customer update failed: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean delete(String id) {
        String sql = "DELETE FROM customers WHERE id=?";
        try (Connection conn = Connect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(" Customer delete failed: " + e.getMessage());
            return false;
        }
    }
}

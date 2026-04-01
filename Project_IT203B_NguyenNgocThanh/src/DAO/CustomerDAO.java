package DAO;

import Util.DBConnection;
import Entity.Customer;

import java.sql.*;

public class CustomerDAO {

    // ===== REGISTER =====
    public boolean register(Customer c) {
        String sql = "INSERT INTO customers(username, fullname, password_hash, role, status) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.openConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getUsername());
            ps.setString(2, c.getFullname());
            ps.setString(3, c.getPasswordHash());
            ps.setString(4, c.getRole());
            ps.setString(5, c.getStatus());

            return ps.executeUpdate() > 0;

        } catch (SQLIntegrityConstraintViolationException e) {
            return false;
        } catch (Exception e) {
            System.err.println("Lỗi đăng ký: " + e.getMessage());
            return false;
        }
    }

    // ===== LOGIN =====
    public Customer login(String username, String passwordHash) {
        String sql = "SELECT * FROM customers WHERE BINARY username=? AND password_hash=? AND status='ACTIVE'";
        try (Connection con = DBConnection.openConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, passwordHash);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Customer c = new Customer();
                c.setCustomerId(rs.getInt("customer_id"));
                c.setUsername(rs.getString("username"));
                c.setFullname(rs.getString("fullname"));
                c.setPasswordHash(rs.getString("password_hash"));
                c.setRole(rs.getString("role"));
                c.setStatus(rs.getString("status"));
                return c;
            }

        } catch (Exception e) {
            System.err.println("Lỗi login: " + e.getMessage());
        }

        return null;
    }

    // ===== THÊM: DANH SÁCH USER =====
    public void getAllCustomers() {

        String sql = "SELECT * FROM customers WHERE role <> 'MANAGER'";

        try (Connection con = DBConnection.openConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean isEmpty = true;

            System.out.println("|================== DANH SÁCH NGƯỜI DÙNG =======================|");
            System.out.printf("|%-10s %-20s %-15s %-15s%n",
                    "ID", "Username", "Role", "Status         |");
            System.out.println("|---------------------------------------------------------------|");

            while (rs.next()) {
                isEmpty = false;

                System.out.printf("|%-10d %-20s %-15s %-15s|\n",
                        rs.getInt("customer_id"),
                        rs.getString("username"),
                        rs.getString("role"),
                        rs.getString("status")
                );
            }
            System.out.println("|---------------------------------------------------------------|");

            if (isEmpty) {
                System.err.println("Không có người dùng nào!");
            }

        } catch (Exception e) {
            System.err.println("Lỗi hiển thị khách hàng: " + e.getMessage());
        }
    }

    // ===== THÊM: SET ROLE CHEF =====
    public void setRoleChef(int customerId) {
        String sql = "UPDATE customers SET role='CHEF' WHERE customer_id=? AND role <> 'MANAGER'";

        try (Connection con = DBConnection.openConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, customerId);
            int rows = ps.executeUpdate();

            if (rows == 0) {
                System.err.println("Không thể phân quyền cho tài khoản MANAGER hoặc không tồn tại!");
            } else {
                System.out.println("Đã phân quyền CHEF!");
            }

        } catch (Exception e) {
            System.err.println("Lỗi phân quyền: " + e.getMessage());
        }
    }

    // ===== THÊM: BAN USER =====
    public void banUser(int customerId) {
        String sql = "UPDATE customers SET status='BANNED' WHERE customer_id=? AND role <> 'MANAGER'";
        try (Connection con = DBConnection.openConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, customerId);
            int rows = ps.executeUpdate();

            if (rows == 0) {
                System.err.println("Không thể ban tài khoản MANAGER hoặc không tồn tại!");
            } else {
                System.out.println("Đã vô hiệu hóa tài khoản!");
            }

        } catch (Exception e) {
            System.err.println("Lỗi vô hiệu hóa: "+ e.getMessage());
        }
    }
}
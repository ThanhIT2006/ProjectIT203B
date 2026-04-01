package DAO;

import Util.DBConnection;

import java.sql.*;

public class TableDAO {

    // ===== CREATE =====
    public void addTable(String name, int capacity) {

        String sql = "INSERT INTO tables(table_name, capacity, status) VALUES (?, ?, 'AVAILABLE')";

        try (Connection con = DBConnection.openConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name.trim());
            ps.setInt(2, capacity);

            ps.executeUpdate();
            System.out.println("Thêm bàn thành công!");

        } catch (Exception e) {
            System.err.println("Lỗi thêm bàn: " + e.getMessage());
        }
    }
    // ===== READ =====
    public void showTables() {

        String sql = "SELECT * FROM tables";

        try (Connection con = DBConnection.openConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean isEmpty = true;

            // Header
            System.out.println("|====================== DANH SÁCH BÀN =====================|");
            System.out.printf("|%-10s %-20s %-10s %-15s%n",
                    "ID", "Tên bàn", "Sức chứa", "Trạng thái     |");
            System.out.println("|----------------------------------------------------------|");

            while (rs.next()) {
                isEmpty = false;

                System.out.printf("|%-10d %-20s %-10d %-15s|\n",
                        rs.getInt("table_id"),
                        rs.getString("table_name"),
                        rs.getInt("capacity"),
                        rs.getString("status")
                );
            }System.out.println("|----------------------------------------------------------|");

            if (isEmpty) {
                System.err.println("Chưa có bàn nào trong hệ thống!");
            }

        } catch (Exception e) {
            System.err.println("Lỗi hiển thị bàn: " + e.getMessage());
        }
    }

    // ===== UPDATE =====
    public void updateTable(int id, String name, int capacity, String status) {

        String sql = "UPDATE tables SET table_name=?, capacity=?, status=? WHERE table_id=?";

        try (Connection con = DBConnection.openConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name.trim());
            ps.setInt(2, capacity);
            ps.setString(3, status.trim());
            ps.setInt(4, id);

            int rows = ps.executeUpdate();

            if (rows == 0) {
                System.err.println("Không tìm thấy bàn!");
            } else {
                System.out.println("Cập nhật bàn thành công!");
            }

        } catch (Exception e) {
            System.err.println("Lỗi cập nhật bàn: " + e.getMessage());
        }
    }

    // ===== DELETE =====
    public void deleteTable(int id) {

        String sql = "DELETE FROM tables WHERE table_id=?";

        try (Connection con = DBConnection.openConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows == 0) {
                System.err.println("Không tìm thấy bàn!");
            } else {
                System.out.println("Xóa bàn thành công!");
            }

        } catch (Exception e) {
            System.err.println("Lỗi xóa bàn: " + e.getMessage());
        }
    }
}
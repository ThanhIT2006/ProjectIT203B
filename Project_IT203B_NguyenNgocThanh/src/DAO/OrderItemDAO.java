package DAO;

import Util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class OrderItemDAO {
    public void showChefMenu() {
        String sql =
                "SELECT oi.order_item_id, m.item_name, oi.status " +
                        "FROM order_items oi " +
                        "JOIN menu_items m ON oi.item_id = m.item_id " +
                        "WHERE oi.status <> 'SERVED'";
        try (Connection con = DBConnection.openConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean isEmpty = true;

            System.out.println("|=============== MÓN ĐANG CHẾ BIẾN ==============|");
            System.out.printf("|%-10s %-20s %-15s%n",
                    "ID", "Tên món", "Trạng thái      |");
            System.out.println("|------------------------------------------------|");

            while (rs.next()) {
                isEmpty = false;

                System.out.printf("|%-10d %-20s %-15s |\n",
                        rs.getInt("order_item_id"),
                        rs.getString("item_name"),
                        rs.getString("status")
                );
            }
            System.out.println("|------------------------------------------------|");
            if (isEmpty) {
                System.err.println("Không có món nào!");
            }

        } catch (Exception e) {
            System.err.println("Lỗi hiển thị món: " + e.getMessage());
        }
    }
    public void updateStatus(int id, String status) {
        String sql = "UPDATE order_items SET status=? WHERE order_item_id=?";

        try (Connection con = DBConnection.openConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows == 0) {
                System.err.println("Không tìm thấy món!");
            } else {
                System.out.println("Cập nhật trạng thái thành công!");
            }

        } catch (Exception e) {
            System.err.println("Lỗi cập nhật: " + e.getMessage());
        }
    }
}

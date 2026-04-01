package DAO;

import Util.DBConnection;
import java.sql.*;

public class MenuDAO {

    // Hiển thị menu
    public void showMenu() {
        String sql = "SELECT * FROM menu_items WHERE stock_quantity > 0";

        try (Connection con = DBConnection.openConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean isEmpty = true;

            System.out.println("\n|========================= DANH SÁCH MÓN ============================|");
            System.out.printf("|%-10s %-25s %-15s %-15s%n",
                    "ID", "Tên món", "Giá", "Số lượng       |");
            System.out.println("---------------------------------------------------------------------|");

            while (rs.next()) {
                isEmpty = false;

                System.out.printf("|%-10d %-25s %-15.2f %-15d|\n",
                        rs.getInt("item_id"),
                        rs.getString("item_name"),
                        rs.getDouble("price"),
                        rs.getInt("stock_quantity")
                );
            }
            System.out.println("---------------------------------------------------------------------|");
            if (isEmpty) {
                System.err.println("Chưa có món nào hoặc hết hàng!");
            }

        } catch (Exception e) {
            System.err.println("Lỗi hiển thị menu: " + e.getMessage());
        }
    }

    // Kiểm tra món tồn tại và còn hàng
//    public boolean isItemAvailable(int itemId) {
//        String sql = "SELECT stock_quantity FROM menu_items WHERE item_id=?";
//        try (Connection con = DBConnection.openConnection();
//             PreparedStatement ps = con.prepareStatement(sql)) {
//            ps.setInt(1, itemId);
//            ResultSet rs = ps.executeQuery();
//            if (rs.next()) {
//                return rs.getInt("stock_quantity") > 0;
//            }
//        } catch (Exception e) {
//            System.err.println("Lỗi kiểm tra món: " + e.getMessage());
//        }
//        return false;
//    }
}

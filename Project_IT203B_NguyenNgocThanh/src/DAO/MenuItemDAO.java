package DAO;

import Util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class MenuItemDAO {

    public void add(String name, double price, String categoryId, int stock) {

        String sql = "INSERT INTO menu_items(item_name, price, category_id, stock_quantity) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.openConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setDouble(2, price);
            ps.setString(3, categoryId);
            ps.setInt(4, stock);

            ps.executeUpdate();
            System.out.println("Thêm món thành công!");

        } catch (Exception e) {
            System.err.println("Lỗi thêm món: " + e.getMessage());
        }
    }

    public void showAll() {
        String sql = "SELECT * FROM menu_items";
        int stt = 1;

        try (Connection con = DBConnection.openConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean isEmpty = true;


            System.out.println("|===================== DANH SÁCH SẢN PHẨM ======================|");
            System.out.printf("|%-5s %-25s %-15s %-15s%n",
                    "STT", "Tên món", "Giá", "Số lượng       |");
            System.out.println("|---------------------------------------------------------------|");

            while (rs.next()) {
                isEmpty = false;

                System.out.printf("|%-5d %-25s %-15.2f %-15d|\n",
                        stt++,
                        rs.getString("item_name"),
                        rs.getDouble("price"),
                        rs.getInt("stock_quantity")
                );
            }
            System.out.println("|---------------------------------------------------------------|");

            if (isEmpty) {
                System.err.println("Chưa có món nào trong thực đơn!");
            }

        } catch (Exception e) {
            System.err.println("Lỗi hiển thị thực đơn: " + e.getMessage());
        }
    }

    public boolean delete(int id) {

        String checkExist = "SELECT 1 FROM menu_items WHERE item_id=?";
        String checkOrder = "SELECT 1 FROM order_items WHERE item_id=?";
        String sql = "DELETE FROM menu_items WHERE item_id=?";

        try (Connection con = DBConnection.openConnection()) {

            // check tồn tại
            PreparedStatement psCheck = con.prepareStatement(checkExist);
            psCheck.setInt(1, id);
            ResultSet rs = psCheck.executeQuery();

            if (!rs.next()) {
                return false;
            }

            // check đã có order chưa
            PreparedStatement psOrder = con.prepareStatement(checkOrder);
            psOrder.setInt(1, id);

            if (psOrder.executeQuery().next()) {
                System.err.println("Món đã được đặt, không thể xóa!");
                return false;
            }

            // delete
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (Exception e) {
            System.err.println("Lỗi DB: " + e.getMessage());
        }

        return false;
    }

    public void updatePrice(int id, double price) {

        String sql = "UPDATE menu_items SET price=? WHERE item_id=?";

        try (Connection con = DBConnection.openConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, price);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows == 0) {
                System.err.println("Không tìm thấy món!");
            } else {
                System.out.println("Cập nhật thành công!");
            }

        } catch (Exception e) {
            System.err.println("Lỗi cập nhật giá: " + e.getMessage());
        }
    }

    public void searchByName(String name) {
        String sql = "SELECT * FROM menu_items WHERE item_name LIKE ?";

        try (Connection con = DBConnection.openConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + name + "%");
            ResultSet rs = ps.executeQuery();

            System.out.println("|================= KẾT QUẢ TÌM KIẾM ===============|");
            System.out.printf("| %-5s  %-25s  %-12s \n", "ID", "Tên món", "Giá            |");
            System.out.println("|--------------------------------------------------|");

            boolean hasData = false;

            while (rs.next()) {
                hasData = true;

                System.out.printf("| %-5d | %-25s | %-12.1f |\n",
                        rs.getInt("item_id"),
                        rs.getString("item_name"),
                        rs.getDouble("price")
                );
            }

            if (!hasData) {
                System.out.printf("| %-49s |\n", "Không tìm thấy món nào!");
            }

            System.out.println("|--------------------------------------------------|");

        } catch (Exception e) {
            System.err.println("Lỗi tìm kiếm món: " + e.getMessage());
        }
    }
}

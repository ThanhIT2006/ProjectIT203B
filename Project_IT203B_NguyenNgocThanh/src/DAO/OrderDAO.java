package DAO;

import Util.DBConnection;
import java.sql.*;
import java.util.Scanner;

public class OrderDAO {
    public void createOrder(int customerId, int tableId, int itemId, int qty) {

        try (Connection con = DBConnection.openConnection()) {

            con.setAutoCommit(false);

            // check table
            String checkTable = "SELECT table_id FROM tables WHERE table_id=?";
            PreparedStatement psTable = con.prepareStatement(checkTable);
            psTable.setInt(1, tableId);

            if (!psTable.executeQuery().next()) {
                System.err.println("Bàn không tồn tại!");
                return;
            }

            // create order
            String insertOrder =
                    "INSERT INTO orders(customer_id, table_id, status, order_time) " +
                            "VALUES (?, ?, 'PENDING', NOW())";

            PreparedStatement psOrder =
                    con.prepareStatement(insertOrder, Statement.RETURN_GENERATED_KEYS);

            psOrder.setInt(1, customerId);
            psOrder.setInt(2, tableId);
            psOrder.executeUpdate();

            ResultSet rs = psOrder.getGeneratedKeys();
            rs.next();
            int orderId = rs.getInt(1);

            // check stock
            String stockSql = "SELECT stock_quantity FROM menu_items WHERE item_id=?";
            PreparedStatement psStock = con.prepareStatement(stockSql);
            psStock.setInt(1, itemId);
            ResultSet rsStock = psStock.executeQuery();

            if (!rsStock.next()) {
                System.err.println("Món không tồn tại!");
                return;
            }

            int stock = rsStock.getInt(1);

            if (qty > stock) {
                System.err.println("Không đủ hàng!");
                return;
            }

            // insert order item
            String insertItem =
                    "INSERT INTO order_items(order_id, item_id, quantity, status) " +
                            "VALUES (?, ?, ?, 'PENDING')";

            PreparedStatement psItem = con.prepareStatement(insertItem);
            psItem.setInt(1, orderId);
            psItem.setInt(2, itemId);
            psItem.setInt(3, qty);
            psItem.executeUpdate();

            // update stock
            String updateStock =
                    "UPDATE menu_items SET stock_quantity = stock_quantity - ? WHERE item_id=?";

            PreparedStatement psUp = con.prepareStatement(updateStock);
            psUp.setInt(1, qty);
            psUp.setInt(2, itemId);
            psUp.executeUpdate();

            con.commit();

            System.out.println("Đặt món thành công!");

        } catch (Exception e) {
            System.err.println("Lỗi order: " + e.getMessage());
        }
    }
    public void trackOrder(int customerId) {

        String sql =
                "SELECT o.order_id, m.item_name, oi.quantity, oi.status " +
                        "FROM orders o " +
                        "JOIN order_items oi ON o.order_id = oi.order_id " +
                        "JOIN menu_items m ON oi.item_id = m.item_id " +
                        "WHERE o.customer_id=?";

        try (Connection con = DBConnection.openConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, customerId);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n|==================== THEO DÕI ĐƠN HÀNG ===================|");
            System.out.printf("|%-10s %-20s %-10s %-15s%n",
                    "OrderID", "Món", "SL", "Trạng thái     |");
            System.out.println("|----------------------------------------------------------|");

            boolean empty = true;

            while (rs.next()) {
                empty = false;

                System.out.printf("|%-10d %-20s %-10d %-15s|\n",
                        rs.getInt("order_id"),
                        rs.getString("item_name"),
                        rs.getInt("quantity"),
                        rs.getString("status")
                );
            }
            System.out.println("|----------------------------------------------------------|");
            if (empty) {
                System.err.println("Chưa có đơn hàng!");
            }

        } catch (Exception e) {
            System.err.println("Lỗi track: " + e.getMessage());
        }
    }
    public void cancelOrder(int customerId, int orderId) {

        try (Connection con = DBConnection.openConnection()) {

            String check =
                    "SELECT status FROM orders WHERE order_id=? AND customer_id=?";

            PreparedStatement ps = con.prepareStatement(check);
            ps.setInt(1, orderId);
            ps.setInt(2, customerId);

            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                System.err.println("Order không tồn tại!");
                return;
            }

            if (!rs.getString(1).equals("PENDING")) {
                System.err.println("Không thể hủy!");
                return;
            }

            String restore =
                    "UPDATE menu_items m " +
                            "JOIN order_items oi ON m.item_id = oi.item_id " +
                            "SET m.stock_quantity = m.stock_quantity + oi.quantity " +
                            "WHERE oi.order_id=?";

            PreparedStatement ps1 = con.prepareStatement(restore);
            ps1.setInt(1, orderId);
            ps1.executeUpdate();

            PreparedStatement ps2 = con.prepareStatement(
                    "DELETE FROM order_items WHERE order_id=?");
            ps2.setInt(1, orderId);
            ps2.executeUpdate();

            PreparedStatement ps3 = con.prepareStatement(
                    "DELETE FROM orders WHERE order_id=?");
            ps3.setInt(1, orderId);
            ps3.executeUpdate();

            System.out.println("Hủy order thành công!");

        } catch (Exception e) {
            System.err.println("Lỗi cancel: " + e.getMessage());
        }
    }
}
package DAO;

import Util.DBConnection;

import java.sql.*;

public class CategoryDAO {

    // ===== CREATE =====
    public boolean addCategory(String id, String name) {

        String checkSql = "SELECT 1 FROM categories WHERE category_id=?";
        String sql = "INSERT INTO categories(category_id, category_name) VALUES (?, ?)";

        try (Connection con = DBConnection.openConnection()) {

            // check trùng
            PreparedStatement psCheck = con.prepareStatement(checkSql);
            psCheck.setString(1, id);
            ResultSet rs = psCheck.executeQuery();

            if (rs.next()) {
                return false;
            }

            // insert
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, id);
            ps.setString(2, name);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.err.println("Lỗi DB: " + e.getMessage());
        }

        return false;
    }

    // ===== READ =====
    public void showCategories() {
        String sql = "SELECT * FROM categories";

        try (Connection con = DBConnection.openConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean isEmpty = true;

            System.out.println("|=========== DANH SÁCH DANH MỤC ==========|");
            System.out.printf("|%-10s %-30s%n", "ID", "Tên danh mục                  |");
            System.out.println("|-----------------------------------------|");

            while (rs.next()) {
                isEmpty = false;

                System.out.printf("|%-10s %-30s|\n",
                        rs.getString("category_id"),
                        rs.getString("category_name")
                );
            }
            System.out.println("|-----------------------------------------|");

            if (isEmpty) {
                System.err.println("Chưa có danh mục nào!");
            }

        } catch (Exception e) {
            System.err.println("Lỗi hiển thị danh mục: " + e.getMessage());
        }
    }

}

package Menu;

import DAO.MenuItemDAO;
import java.util.Scanner;

public class MenuItemMenu {

    private Scanner sc;
    private MenuItemDAO menuDAO = new MenuItemDAO();

    public MenuItemMenu(Scanner sc) {
        this.sc = sc;
    }

    public void showMenu() {

        int choice = 0;

        do {
            System.out.println("\n|===== QUẢN LÝ MÓN ĂN =====|");
            System.out.println("|--------------------------|");
            System.out.println("|1. Hiển thị món           |");
            System.out.println("|2. Thêm món               |");
            System.out.println("|3. Sửa giá                |");
            System.out.println("|4. Xóa món                |");
            System.out.println("|5. Tìm kiếm               |");
            System.out.println("|6. Thoát                  |");
            System.out.println("|--------------------------|");
            System.out.print("| Chọn: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.err.println("Nhập số!");
                continue;
            }

            switch (choice) {

                case 1:
                    menuDAO.showAll();
                    break;

                case 2:

                    String name = inputNotBlank("Tên món: ");
                    double price = inputDouble("Giá: ");
                    String cateId = inputNotBlank("Category ID: ");
                    int stock = inputInt("Stock: ");

                    menuDAO.add(name, price, cateId, stock);
                    break;

                case 3:

                    int idUp = inputInt("ID cần sửa: ");
                    double newPrice = inputDouble("Giá mới: ");

                    menuDAO.updatePrice(idUp, newPrice);
                    break;

                case 4:

                    while (true) {
                        int idDel = inputInt("ID cần xóa: ");

                        boolean success = menuDAO.delete(idDel);

                        if (success) {
                            System.out.println("Xóa thành công!");
                            break;
                        } else {
                            System.err.println("ID không tồn tại, nhập lại!");
                        }
                    }
                    break;

                case 5:

                    String key = inputNotBlank("Tên cần tìm: ");
                    menuDAO.searchByName(key);
                    break;

                case 6:
                    System.out.println("Thoát quản lý món...");
                    return;

                default:
                    System.err.println("Sai lựa chọn!");
            }

        } while (choice != 6);
    }
    private String inputNotBlank(String label) {
        System.out.print(label);

        while (true) {
            String input = sc.nextLine().trim();

            if (input.isEmpty()) {
                System.err.print("Không được để trống! Nhập lại: ");
                continue;
            }

            return input;
        }
    }
    private int inputInt(String label) {
        System.out.print(label);
        while (true) {

            String input = sc.nextLine().trim();

            if (input.isEmpty()) {
                System.err.print("Không được để trống!Nhập lại: ");
                continue;
            }

            try {
                int value = Integer.parseInt(input);

                if (value > 0) return value;

                System.err.println("Phải > 0!");
            } catch (Exception e) {
                System.err.println("Phải là số nguyên!");
            }
        }
    }
    private double inputDouble(String label) {
        System.out.print(label);
        while (true) {

            String input = sc.nextLine().trim();

            if (input.isEmpty()) {
                System.err.print("Không được để trống!Nhập lại: ");
                continue;
            }

            try {
                double value = Double.parseDouble(input);

                if (value > 0) return value;

                System.err.println("Giá phải > 0!");
            } catch (Exception e) {
                System.err.println("Phải là số!");
            }
        }
    }
}
package Menu;

import DAO.CategoryDAO;

import java.util.Scanner;

public class CategoryMenu {

    private Scanner sc;
    private CategoryDAO categoryDAO;

    public CategoryMenu(Scanner sc) {
        this.sc = sc;
        this.categoryDAO = new CategoryDAO();
    }

    public void showMenu() {
        int choice = 0;

        do {
            System.out.println("\n|===== QUẢN LÝ DANH MỤC =====|");
            System.out.println("|----------------------------|");
            System.out.println("|1. Xem danh mục             |");
            System.out.println("|2. Thêm danh mục            |");
            System.out.println("|3. Thoát                    |");
            System.out.println("|----------------------------|");
            System.out.print("| Chọn: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.err.println("Nhập số!");
                continue;
            }

            switch (choice) {

                case 1:
                    categoryDAO.showCategories();
                    pause(sc);
                    break;

                case 2: {

                    String id = inputNotBlank("Mã danh mục: ");
                    String name = inputNotBlank("Tên danh mục: ");

                    boolean success = categoryDAO.addCategory(id, name);

                    if (success) {
                        System.out.println("Thêm danh mục thành công!");
                    } else {
                        System.err.println("Thêm thất bại (có thể trùng mã)!");
                    }

                    pause(sc);
                    break;
                }

                case 3:
                    System.out.println("Thoát menu danh mục");
                    break;

                default:
                    System.err.println("Sai lựa chọn!");
            }

        } while (choice != 3);
    }
    public static void pause(Scanner sc) {
        System.out.println("\nNhấn Enter để tiếp tục...");
        sc.nextLine();
    }
    private String inputNotBlank(String label) {
        System.out.print(label);
        while (true) {

            String input = sc.nextLine().trim();

            if (input.isEmpty()) {
                System.err.print("Không được để trống!Nhập lại: ");
                continue;
            }

            return input;
        }
    }
}
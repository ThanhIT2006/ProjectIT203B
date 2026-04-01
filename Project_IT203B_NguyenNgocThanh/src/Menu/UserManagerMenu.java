package Menu;

import DAO.CustomerDAO;

import java.util.Scanner;

public class UserManagerMenu {

    private Scanner sc;
    private CustomerDAO customerDAO;
    int choice;

    public UserManagerMenu(Scanner sc) {
        this.sc = sc;
        this.customerDAO = new CustomerDAO();
    }

    public void showMenu() {
        do {
            System.out.println("\n|===== QUẢN LÝ NGƯỜI DÙNG =====|");
            System.out.println("|------------------------------|");
            System.out.println("|1. Xem danh sách người dùng   |");
            System.out.println("|2. Phân quyền CHEF            |");
            System.out.println("|3. Khóa tài khoản             |");
            System.out.println("|4. Thoát                      |");
            System.out.println("|------------------------------|");
            System.out.print("| Chọn: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.err.println("Nhập số!");
                continue;
            }

            switch (choice) {

                case 1: {
                    customerDAO.getAllCustomers();
                    pause(sc);
                    break;
                }

                case 2: {
                    int id = inputInt("Nhập ID user cần set CHEF: ");
                    customerDAO.setRoleChef(id);
                    pause(sc);
                    break;
                }

                case 3: {
                    int id = inputInt("Nhập ID user cần khóa: ");
                    customerDAO.banUser(id);
                    pause(sc);
                    break;
                }

                case 4:
                    System.out.println("Thoát quản lý người dùng...");
                    break;

                default:
                    System.err.println("Lựa chọn không hợp lệ!");
            }

        } while (choice != 4);
    }

    public static void pause(Scanner sc) {
        System.out.println("\nNhấn Enter để tiếp tục...");
        sc.nextLine();
    }

    // ===== INPUT INT =====
    private int inputInt(String label) {
        System.out.print(label);
        while (true) {
            String input = sc.nextLine().trim();

            if (input.isEmpty()) {
                System.err.print("Không được để trống! Nhập lại: ");
                continue;
            }

            try {
                int value = Integer.parseInt(input);

                if (value > 0) return value;

                System.err.println("Phải > 0!");
            } catch (Exception e) {
                System.err.println("Phải là số!");
            }
        }
    }
}

package Menu;

import DAO.MenuItemDAO;
import DAO.TableDAO;
import DAO.CustomerDAO;

import java.util.Scanner;

public class ManagerMenu {
    private Scanner sc;

    public ManagerMenu(Scanner sc) {
        this.sc = sc;
    }
    private MenuItemDAO menuDAO = new MenuItemDAO();
    private TableDAO tableDAO = new TableDAO();
    private CustomerDAO customerDAO = new CustomerDAO();

    private int choice;
    public void showMenu() {

        do {
            System.out.println("\n|===== MENU QUẢN LÝ=====|");
            System.out.println("|-----------------------|");
            System.out.println("|1. Quản lý danh mục    |");
            System.out.println("|2. Quản lý món ăn      |");
            System.out.println("|3. Quản lý bàn         |");
            System.out.println("|4. Quản lý người dùng  |");
            System.out.println("|5. Thoát               |");
            System.out.println("|-----------------------|");
            System.out.print("| Chọn: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.err.println("Nhập số!");
                continue;
            }

            switch (choice) {

                case 1:
                    new CategoryMenu(sc).showMenu();
                    break;
                case 2:
                    new MenuItemMenu(sc).showMenu();
                    break;
                case 3:
                    new TableMenu(sc).showMenu();
                    break;
                case 4:
                    new UserManagerMenu(sc).showMenu();
                    break;
                case 5:
                    System.out.println("Thoát menu quản lý...");
                    return;
                default:
                    System.err.println("Sai lựa chọn!");
            }

        } while (choice != 5);
    }
    public static void pause(Scanner sc) {
        System.out.println("\nNhấn Enter để tiếp tục...");
        sc.nextLine();
    }
}
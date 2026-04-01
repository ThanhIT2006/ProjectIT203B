package Menu;

import DAO.OrderItemDAO;

import java.util.Scanner;

public class ChefMenu {

    private Scanner sc;
    private OrderItemDAO orderItemDAO;
    int choice;

    public ChefMenu(Scanner sc) {
        this.sc = sc;
        this.orderItemDAO = new OrderItemDAO();
    }

    public void showMenu() {
        do {
            System.out.println("\n|======== MENU ĐẦU BẾP =========|");
            System.out.println("|-------------------------------|");
            System.out.println("|1. Xem món đang được gọi       |");
            System.out.println("|2. Cập nhật trạng thái món     |");
            System.out.println("|3. Thoát                       |");
            System.out.println("|-------------------------------|");
            System.out.print("| Chọn: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.err.println("Nhập số!");
                continue;
            }

            switch (choice) {

                case 1: {
                    orderItemDAO.showChefMenu();
                    pause(sc);
                    break;
                }

                case 2: {
                    int id = inputInt("Nhập ID món: ");

                    System.out.println("Chọn trạng thái:");
                    System.out.println("1. PENDING");
                    System.out.println("2. COOKING");
                    System.out.println("3. READY");
                    System.out.println("4. SERVED");

                    int st = inputInt("Chọn: ");
                    String status = mapStatus(st);

                    if (status == null) {
                        System.err.println("Trạng thái không hợp lệ!");
                    } else {
                        orderItemDAO.updateStatus(id, status);
                    }

                    pause(sc);
                    break;
                }

                case 3:
                    System.out.println("Thoát menu đầu bếp...");
                    break;

                default:
                    System.err.println("Lựa chọn không hợp lệ!");
            }

        } while (choice != 3);
    }

    // ===== MAP STATUS =====
    private String mapStatus(int choice) {
        switch (choice) {
            case 1: return "PENDING";
            case 2: return "COOKING";
            case 3: return "READY";
            case 4: return "SERVED";
            default: return null;
        }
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

    // ===== PAUSE =====
    public static void pause(Scanner sc) {
        System.out.println("\nNhấn Enter để tiếp tục...");
        sc.nextLine();
    }
}

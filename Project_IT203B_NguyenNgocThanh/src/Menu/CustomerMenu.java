package Menu;

import DAO.MenuDAO;
import DAO.OrderDAO;
import java.util.Scanner;
import DAO.TableDAO;
public class CustomerMenu {

    private final Scanner sc = new Scanner(System.in);
    private final MenuDAO menuDAO = new MenuDAO();
    private final OrderDAO orderDAO = new OrderDAO();
    private final TableDAO tableDAO = new TableDAO();
    public void showMenu(int customerId) {

        int choice;

        do {
            System.out.println("\n|===== MENU KHÁCH HÀNG =====|");
            System.out.println("|---------------------------|");
            System.out.println("|1. Xem menu                |");
            System.out.println("|2. Xem bàn                 |");
            System.out.println("|3. Đặt bàn và gọi món      |");
            System.out.println("|4. Theo dõi món            |");
            System.out.println("|5. Hủy món                 |");
            System.out.println("|6. Thoát                   |");
            System.out.println("|---------------------------|");
            System.out.print("| Chọn: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.err.println("Nhập số!");
                continue;
            }

            switch (choice) {

                case 1:
                    menuDAO.showMenu();
                    pause(sc);
                    break;

                case 2:
                    tableDAO.showTables();
                    pause(sc);
                    break;

                case 3:
                    int tableId = inputInt("Nhập Id bàn: ");
                    int itemId = inputInt("Nhập Id món ăn: ");
                    int qty = inputInt("Nhập số lượng: ");

                    orderDAO.createOrder(customerId, tableId, itemId, qty);
                    pause(sc);
                    break;

                case 4:
                    orderDAO.trackOrder(customerId);
                    pause(sc);
                    break;

                case 5:
                    int orderId = inputInt("Nhập order ID: ");
                    orderDAO.cancelOrder(customerId, orderId);
                    pause(sc);
                    break;

                case 6:
                    System.out.println("Thoát menu khách hàng...");
                    return;

                default:
                    System.err.println("Sai lựa chọn!");
            }

        } while (true);
    }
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

                if (value <= 0) {
                    System.err.println("Phải > 0!");
                    continue;
                }

                return value;

            } catch (Exception e) {
                System.err.println("Phải là số!");
            }
        }
    }

    public static void pause(Scanner sc) {
        System.out.println("\nNhấn Enter để tiếp tục...");
        sc.nextLine();
    }
}
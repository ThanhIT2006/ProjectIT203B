package Menu;
import DAO.TableDAO;

import java.util.Scanner;

public class TableMenu {

    private Scanner sc;
    private TableDAO tableDAO;
    int choice;
    public TableMenu(Scanner sc) {
        this.sc = sc;
        this.tableDAO = new TableDAO();
    }

    public void showMenu() {
        do {
            System.out.println("\n|===== QUẢN LÝ BÀN ĂN =====|");
            System.out.println("|-------------------------|");
            System.out.println("|1. Xem danh sách bàn     |");
            System.out.println("|2. Thêm bàn              |");
            System.out.println("|3. Sửa bàn               |");
            System.out.println("|4. Xóa bàn               |");
            System.out.println("|5. Thoát                 |");
            System.out.println("|-------------------------|");
            System.out.print("| Chọn: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.err.println("Nhập số!");
                continue;
            }

            switch (choice) {

                case 1: {
                    tableDAO.showTables();
                    pause(sc);
                    break;
                }

                case 2: {
                    String name = inputNotBlank("Tên bàn: ");
                    int cap = inputInt("Sức chứa: ");

                    tableDAO.addTable(name, cap);
                    pause(sc);
                    break;
                }

                case 3: {
                    int id = inputInt("ID bàn: ");
                    String name = inputNotBlank("Tên mới: ");
                    int cap = inputInt("Sức chứa mới: ");
                    String status = inputStatus();

                    tableDAO.updateTable(id, name, cap, status);
                    pause(sc);
                    break;
                }

                case 4: {
                    int id = inputInt("ID bàn xóa: ");
                    tableDAO.deleteTable(id);
                    pause(sc);
                    break;
                }

                case 5:
                    System.out.println("Thoát quản lý bàn...");
                    break;

                default:
                    System.err.println("Lựa chọn không hợp lệ!");
            }

        } while (choice != 5);
    }
    public static void pause(Scanner sc) {
        System.out.println("\nNhấn Enter để tiếp tục...");
        sc.nextLine();
    }
    private String inputNotBlank(String label) {
        System.out.print(label);
        while (true) {
            String input = sc.nextLine().trim();

            if (!input.isEmpty()) return input;

            System.err.print("Không được để trống! Nhập lại: ");
        }
    }
    private int inputInt(String label) {
        System.out.print(label);
        while (true) {
            String input = sc.nextLine().trim();

            if (input.isEmpty()) {
                System.err.print("Không được để trống! Nhập lại:");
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
    private String inputStatus() {
        System.out.print("Trạng thái (AVAILABLE / OCCUPIED): ");
        while (true) {
            String input = sc.nextLine().trim().toUpperCase();

            if (input.equals("AVAILABLE") || input.equals("OCCUPIED")) {
                return input;
            }

            System.err.println("Chỉ nhập AVAILABLE/OCCUPIED và không được để trống!");
        }
    }
}
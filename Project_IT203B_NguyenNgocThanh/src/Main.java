import Entity.Customer;
import Menu.ChefMenu;
import Menu.CustomerMenu;
import Menu.ManagerMenu;
import Register_Login.Login;
import Register_Login.Register;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Register register = new Register();
        Login login = new Login();

        int choice = 0;

        do {
            System.out.println("|===== HỆ THỐNG QUẢN LÝ NHÀ HÀNG =====|");
            System.out.println("|-------------------------------------|");
            System.out.println("|1. Đăng ký                           |");
            System.out.println("|2. Đăng nhập                         |");
            System.out.println("|3. Thoát                             |");
            System.out.println("|-------------------------------------|");
            System.out.print("| Chọn chức năng: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.err.println("Nhập số!");
                continue;
            }

            switch (choice) {

                case 1:
                    register.registerUser(sc);
                    pause(sc);
                    break;

                case 2:
                    Customer user = login.loginUser(sc);

                    if (user == null) break;

                    switch (user.getRole().toUpperCase()) {

                        case "MANAGER":
                            new ManagerMenu(sc).showMenu();
                            break;

                        case "CHEF":
                            new ChefMenu(sc).showMenu();
                            break;

                        case "CUSTOMER":
                            new CustomerMenu().showMenu(user.getCustomerId());
                            break;

                        default:
                            System.err.println("Sai role!");
                    }
                    break;

                case 3:
                    System.out.println("Thoát chương trình...");
                    return;

                default:
                    System.err.println("Sai lựa chọn!");
            }

        } while (true);
    }

    public static void pause(Scanner sc) {
        System.out.println("\nNhấn Enter...");
        sc.nextLine();
    }

}
package Register_Login;

import Entity.Customer;
import java.util.Scanner;

public class Login {
    private CustomerService service = new CustomerService();
    public Customer loginUser(Scanner sc) {

        System.out.print("Nhập username: ");
        String username = sc.nextLine();

        System.out.print("Nhập password: ");
        String password = sc.nextLine();

        Customer c = service.login(username, password);

        if (c == null) {
            System.err.println("Đăng nhập thất bại!");
            pressEnter(sc);
            return null;
        }

        System.out.println("Đăng nhập thành công!");
        return c;
    }
    public static void pressEnter(Scanner sc) {
        System.out.println("\nNhấn Enter để tiếp tục...");
        sc.nextLine();
    }
}
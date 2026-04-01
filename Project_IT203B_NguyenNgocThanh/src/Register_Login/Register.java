package Register_Login;

import java.util.Scanner;

public class Register {
    private CustomerService service = new CustomerService();

    public void registerUser(Scanner sc) {

        System.out.print("Nhập username: ");
        String username = sc.nextLine().trim();

        System.out.print("Nhập full name: ");
        String fullname = sc.nextLine().trim();

        System.out.print("Nhập password: ");
        String password = sc.nextLine();

        String role = "CUSTOMER";

        if (username.isEmpty() || fullname.isEmpty() || password.isEmpty()) {
            System.err.println("Đăng ký thất bại! Không được để trống thông tin.");
            return;
        }

        if (username.contains(" ")) {
            System.err.println("Username không được chứa khoảng trắng!");
            return;
        }

        boolean success = service.register(username, fullname, password, role);

        if (success) {
            System.out.println("Đăng ký thành công!");
        } else {
            System.err.println("Đăng ký thất bại! Username đã tồn tại.");
        }
    }
}
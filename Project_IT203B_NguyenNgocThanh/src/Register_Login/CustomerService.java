package Register_Login;

import DAO.CustomerDAO;
import Entity.Customer;

public class CustomerService {
    private CustomerDAO dao = new CustomerDAO();

    // Đăng ký
    public boolean register(String username, String fullname, String password, String role) {
        Customer c = new Customer();
        c.setUsername(username);
        c.setFullname(fullname);
        c.setPasswordHash(password);
        c.setRole(role.trim().toUpperCase());
        c.setStatus("ACTIVE");
        return dao.register(c);
    }

    // Đăng nhập
    public Customer login(String username, String password) {
        return dao.login(username, password);
    }
}

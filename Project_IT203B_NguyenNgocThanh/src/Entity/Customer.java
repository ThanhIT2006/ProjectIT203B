package Entity;

public class Customer {
    private int customerId;
    private String username;
    private String fullname;
    private String passwordHash;
    private String role;
    private String status;
    public Customer() {

    }
    public Customer(int customerId, String username, String fullname, String passwordHash, String role, String status) {
        this.customerId = customerId;
        this.username = username;
        this.fullname = fullname;
        this.passwordHash = passwordHash;
        this.role = role;
        this.status = status;
    }

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getFullname() { return fullname; }
    public void setFullname(String fullname) { this.fullname = fullname; }

    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
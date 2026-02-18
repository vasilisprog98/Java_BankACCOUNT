package BankAccount;

public class Account {

    // ===== ENUM =====
    public enum AccountStatus {
        ACTIVE("Account is active"),
        BLOCKED("Account is blocked"),
        CLOSED("Account is closed");

        private final String description;

        AccountStatus(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }

        public boolean canOperate() {
            return this == ACTIVE;
        }
    }

    // ===== FIELDS =====
    private final String number;
    private double balance;
    private String customerName;
    private String customerEmail;
    private String customerPhone;
    private AccountStatus status = AccountStatus.ACTIVE;

    // ===== CONSTRUCTORS =====

    // Full constructor
    public Account(String number, double balance, String customerName,
                   String customerEmail, String customerPhone) {
        this.number = number;
        this.balance = balance;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.customerPhone = customerPhone;
    }

    // Constructor without balance
    public Account(String number, String customerName,
                   String customerEmail, String customerPhone) {
        this(number, 0.0, customerName, customerEmail, customerPhone);
    }

    // Constructor with name & email only
    public Account(String customerName, String customerEmail) {
        this("000000", 0.0, customerName, customerEmail, "N/A");
    }

    // Default constructor
    public Account() {
        this("000000", 0.0, "Default Name", "default@email.com", "0000000000");
    }

    // ===== BUSINESS METHODS =====

    public boolean canOperate() {
        return status.canOperate();
    }

    public void depositFunds(double amount) {
        if (!status.canOperate()) {
            System.out.println("Account is not active.");
            return;
        }
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }
        balance += amount;
        System.out.println("Deposit of $" + amount + " made. New balance: $" + balance);
    }

    public void withdrawFunds(double amount) {
        if (!status.canOperate()) {
            System.out.println("Account is not active.");
            return;
        }
        if (amount <= 0 || amount > balance) {
            System.out.println("Insufficient funds.");
            return;
        }
        balance -= amount;
        System.out.println("Withdrawal of $" + amount + " made. New balance: $" + balance);
    }

    // ===== STATUS CONTROL =====

    public void blockAccount() {
        if (status == AccountStatus.ACTIVE) {
            status = AccountStatus.BLOCKED;
        }
    }

    public void activateAccount() {
        if (status == AccountStatus.BLOCKED) {
            status = AccountStatus.ACTIVE;
        }
    }

    public void closeAccount() {
        status = AccountStatus.CLOSED;
    }

    // ===== GETTERS =====

    public String getNumber() {
        return number;
    }

    public double getBalance() {
        return balance;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public AccountStatus getStatus() {
        return status;
    }

    // ===== SETTERS =====

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }

    // ===== toString =====
    @Override
    public String toString() {
        return "Account{" +
                "number='" + number + '\'' +
                ", balance=" + balance +
                ", customerName='" + customerName + '\'' +
                ", status=" + status +
                '}';
    }
}

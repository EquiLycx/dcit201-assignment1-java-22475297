//Seyab Desmond, 22475297, DCIT 201, Assignment 1, Q1
public class MoMoWallet {
    public static final double DAILY_LIMIT = 5000.00;

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (ownerName == null || ownerName.isBlank()) {
            throw new IllegalArgumentException("Owner name cannot be null or empty.");
        }
        if (phoneNumber == null || phoneNumber.isBlank()) {
            throw new IllegalArgumentException("Phone number must be 10 digits starting with '0'.");
        }
        if (!phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException("Phone number must be 10 digits starting with '0'.");
        }
        if (pin == null || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("PIN must be a 4-digit number.");
        }
        this.ownerName = ownerName.trim();
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactionCount++;
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    public boolean withdraw(double amount, String enteredPin) {
        if (enteredPin == null || !pin.equals(enteredPin)) {
            System.out.println("Incorrect PIN.");
            return false;
        }
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return false;
        }
        if (withdrawnToday + amount > DAILY_LIMIT) {
            System.out.println("Daily withdrawal limit exceeded.");
            return false;
        }
        if (amount > balance) {
            System.out.println("Insufficient balance.");
            return false;
        }

        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }

    public boolean transfer(MoMoWallet recipient, double amount, String enteredPin) {
        if (recipient == null) {
            System.out.println("Recipient wallet cannot be null.");
            return false;
        }
        if (recipient == this) {
            System.out.println("Transfer cannot be made to the same wallet.");
            return false;
        }
        if (!withdraw(amount, enteredPin)) {
            System.out.println("Transfer failed.");
            return false;
        }

        recipient.deposit(amount);
       
        return true;
    }

    public boolean changePin(String oldPin, String newPin) {
        if (oldPin == null || !pin.equals(oldPin)) {
            System.out.println("Incorrect old PIN.");
            return false;
        }
       if (newPin == null || !newPin.matches("\\d{4}")) {
            System.out.println("New PIN must be a 4-digit number.");
            return false;
        }
        pin = newPin;
        return true;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(phoneNumber.length() - 3);
    }


    public String getMaskedPin() {
        return pin.replaceAll(".", "*");
    }

    @Override
    public String toString() {
        return "MoMoWallet{" +
                "ownerName='" + ownerName + '\'' +
                ", phoneNumber='" + getMaskedPhone() + '\'' +
                ", balance=" + balance +
                ", withdrawnToday=" + withdrawnToday +
                ", transactionCount=" + transactionCount +
                '}';
    }
}

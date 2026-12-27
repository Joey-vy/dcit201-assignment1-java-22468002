// Name: Nortey Joseph Nii Yeboah | Student ID: 22468002 | Question 1 (Encapsulation)

public class MoMoWallet {
    public static final double DAILY_LIMIT = 5000.0;

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (ownerName == null || ownerName.trim().equals("")) {
            throw new IllegalArgumentException("Owner name cannot be empty.");
        }
        if (checkPhone(phoneNumber) == false) {
            throw new IllegalArgumentException("Phone number must be 10 digits starting with 0.");
        }
        if (checkPin(pin) == false) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits.");
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0;
        this.withdrawnToday = 0;
        this.transactionCount = 0;
    }

    private boolean checkPhone(String phone) {
        if (phone == null || phone.length() != 10) {
            return false;
        }
        if (phone.charAt(0) != '0') {
            return false;
        }
        for (int i = 0; i < phone.length(); i++) {
            char c = phone.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
        }
        return true;
    }

    private boolean checkPin(String p) {
        if (p == null || p.length() != 4) {
            return false;
        }
        for (int i = 0; i < p.length(); i++) {
            char c = p.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
        }
        return true;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance = balance + amount;
        transactionCount = transactionCount + 1;
        return true;
    }

    public boolean withdraw(double amount, String enteredPin) {
        if (enteredPin == null || !this.pin.equals(enteredPin)) {
            return false;
        }
        if (amount <= 0) {
            return false;
        }
        if (amount > balance) {
            return false;
        }
        if (withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }

        balance = balance - amount;
        withdrawnToday = withdrawnToday + amount;
        transactionCount = transactionCount + 1;
        return true;
    }

    public boolean transfer(MoMoWallet receiver, double amount, String enteredPin) {
        if (receiver == null || receiver == this) {
            return false;
        }
        boolean success = withdraw(amount, enteredPin);
        if (success == true) {
            receiver.deposit(amount);
            return true;
        }
        return false;
    }

    public boolean changePin(String oldPin, String newPin) {
        if (oldPin == null || !this.pin.equals(oldPin)) {
            return false;
        }
        if (checkPin(newPin) == false) {
            return false;
        }
        this.pin = newPin;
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
        String firstPart = phoneNumber.substring(0, 3);
        String lastPart = phoneNumber.substring(7);
        return firstPart + "****" + lastPart;
    }

    @Override
    public String toString() {
        return ownerName + " (" + getMaskedPhone() + "): GHS " + String.format("%.2f", balance);
    }
}

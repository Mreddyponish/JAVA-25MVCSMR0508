package LabPrograms.BankAccount03;

class BankAccount {

    private double balance;

    // Setter method
    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Negative balance not allowed!");
        }
    }

    // Getter method
    public double getBalance() {
        return balance;
    }
}

public class BankAccEx {

    public static void main(String[] args) {

        BankAccount b1 = new BankAccount();

        // Setting valid balance
        b1.setBalance(5000);
        System.out.println("Balance: "+ b1.getBalance());

        //Trying to set negative balance
        b1.setBalance(-2000);

        // Getting balance
        System.out.println("Balance: " + b1.getBalance());
    }
}
import java.util.Scanner;

// Account Class (Encapsulation)
class Account {
    private double balance;

    // Constructor (Parameterized)
    Account(double balance) {
        this.balance = balance;
    }

    // Method to withdraw money
    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount");
        } else if (amount > balance) {
            System.out.println("Error: Insufficient balance");
        } else {
            balance -= amount;
            System.out.println("Transaction successful");
        }
    }

    // Method to check balance
    double getBalance() {
        return balance;
    }
}

// ATM Class
class ATM {
    static int PIN = 1234;

    boolean authenticate(int enteredPin) {
        return enteredPin == PIN;
    }
}

// Main Class
public class ATMSimulation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Account acc = new Account(2000); // Initial Balance
        ATM atm = new ATM();

        try {
            System.out.print("Enter PIN: ");
            int pin = sc.nextInt();

            if (!atm.authenticate(pin)) {
                System.out.println("Incorrect PIN. Access Denied.");
                return;
            }

            int choice;

            while (true) {
                System.out.println("\n1. Withdraw");
                System.out.println("2. Check Balance");
                System.out.println("3. Exit");

                System.out.print("Enter choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.print("Enter amount: ");
                        double amount = sc.nextDouble();
                        acc.withdraw(amount);
                        break;

                    case 2:
                        System.out.println("Balance: " + acc.getBalance());
                        break;

                    case 3:
                        System.out.println("Thank you for using ATM");
                        return;

                    default:
                        System.out.println("Invalid choice");
                }
            }

        } catch (Exception e) {
            System.out.println("Invalid input. Please enter numeric values.");
        }
    }
}

import java.util.Scanner;
import java.util.List;

public class ATM {
    private static Bank bank = new Bank();
    private static User currentUser;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("---------- WELCOME TO THE ATM ----------");
        
        if (login()) {
            showMenu();
        } else {
            System.out.println("Too many failed attempts. Goodbye!");
        }
    }

    private static boolean login() {
        int attempts = 0;
        while (attempts < 3) {
            System.out.print("\nEnter User ID: ");
            String id = scanner.nextLine();
            System.out.print("Enter User PIN: ");
            String pin = scanner.nextLine();

            currentUser = bank.authenticate(id, pin);
            if (currentUser != null) {
                System.out.println("\nLogin Successful! Welcome, " + id);
                return true;
            } else {
                attempts++;
                System.out.println("Invalid credentials. Attempts left: " + (3 - attempts));
            }
        }
        return false;
    }

    private static void showMenu() {
        boolean quit = false;
        while (!quit) {
            System.out.println("\n----- ATM MENU -----");
            System.out.println("1. Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Quit");
            System.out.print("Select an option (1-5): ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1": showHistory(); break;
                case "2": withdraw(); break;
                case "3": deposit(); break;
                case "4": transfer(); break;
                case "5": 
                    System.out.println("Thank you for using our ATM. Goodbye!");
                    quit = true; 
                    break;
                default: 
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void showHistory() {
        System.out.println("\n--- Transaction History ---");
        List<Transaction> history = currentUser.getAccount().getHistory();
        if (history.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            for (Transaction t : history) {
                System.out.println(t);
            }
        }
        System.out.println("Current Balance: $" + currentUser.getAccount().getBalance());
    }

    private static void deposit() {
        System.out.print("\nEnter amount to deposit: ");
        try {
            double amount = Double.parseDouble(scanner.nextLine());
            if (amount > 0) {
                currentUser.getAccount().deposit(amount);
                System.out.println("Success! Amount deposited.");
            } else {
                System.out.println("Invalid amount.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid numeric value.");
        }
    }

    private static void withdraw() {
        System.out.print("\nEnter amount to withdraw: ");
        try {
            double amount = Double.parseDouble(scanner.nextLine());
            if (amount > 0) {
                if (currentUser.getAccount().withdraw(amount)) {
                    System.out.println("Success! Please collect your cash.");
                } else {
                    System.out.println("Insufficient balance!");
                }
            } else {
                System.out.println("Invalid amount.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid numeric value.");
        }
    }

    private static void transfer() {
        System.out.print("\nEnter recipient User ID: ");
        String recipientId = scanner.nextLine();
        User recipient = bank.getUser(recipientId);

        if (recipient == null) {
            System.out.println("Recipient not found!");
            return;
        }

        if (recipientId.equals(currentUser.getUserId())) {
            System.out.println("You cannot transfer to yourself!");
            return;
        }

        System.out.print("Enter amount to transfer: ");
        try {
            double amount = Double.parseDouble(scanner.nextLine());
            if (amount > 0) {
                if (currentUser.getAccount().withdraw(amount)) {
                    recipient.getAccount().deposit(amount);
                    // Update descriptions
                    currentUser.getAccount().addTransaction("Transfer Out", amount, "Sent to " + recipientId);
                    recipient.getAccount().addTransaction("Transfer In", amount, "Received from " + currentUser.getUserId());
                    System.out.println("Transfer successful!");
                } else {
                    System.out.println("Insufficient balance!");
                }
            } else {
                System.out.println("Invalid amount.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid numeric value.");
        }
    }
}

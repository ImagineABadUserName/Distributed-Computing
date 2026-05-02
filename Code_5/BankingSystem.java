import java.io.*;
import java.util.*;

public class BankingSystem {
    private static final String FILE_NAME = "accounts.dat";
    private static HashMap<String, Account> accounts = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        loadData(); // Load existing accounts from file on startup

        while (true) {
            System.out.println("\n===== BANKING SYSTEM MENU =====");
            System.out.println("1. Create Account");
            System.out.println("2. Search Account");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Display Account Details");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1: createAccount(); break;
                case 2: searchAccount(); break;
                case 3: performDeposit(); break;
                case 4: performWithdraw(); break;
                case 5: displayAccount(); break;
                case 6:
                    saveData(); // Save data before exiting
                    System.out.println("Data saved. Exiting application...");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    private static void createAccount() {
        System.out.print("Enter Account Number: ");
        String accNo = scanner.nextLine();
        System.out.print("Enter Customer Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Initial Balance: ");
        double balance = scanner.nextDouble();

        Account acc = new Account(accNo, name, balance);
        accounts.put(accNo, acc);
        saveData(); // Immediate persistence
        System.out.println("Account created successfully!");
    }

    private static void searchAccount() {
        System.out.print("Enter Account Number to search: ");
        String accNo = scanner.nextLine();
        if (accounts.containsKey(accNo)) {
            System.out.println("Account Found!");
            System.out.println(accounts.get(accNo));
        } else {
            System.out.println("Account not found.");
        }
    }

    private static void performDeposit() {
        System.out.print("Enter Account Number: ");
        String accNo = scanner.nextLine();
        if (accounts.containsKey(accNo)) {
            System.out.print("Enter amount to deposit: ");
            double amount = scanner.nextDouble();
            accounts.get(accNo).deposit(amount);
            saveData();
            System.out.println("Deposit successful. New Balance: " + accounts.get(accNo).getBalance());
        } else {
            System.out.println("Account not found.");
        }
    }

    private static void performWithdraw() {
        System.out.print("Enter Account Number: ");
        String accNo = scanner.nextLine();
        if (accounts.containsKey(accNo)) {
            System.out.print("Enter amount to withdraw: ");
            double amount = scanner.nextDouble();
            try {
                accounts.get(accNo).withdraw(amount);
                saveData();
                System.out.println("Withdrawal successful. Remaining Balance: " + accounts.get(accNo).getBalance());
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        } else {
            System.out.println("Account not found.");
        }
    }

    private static void displayAccount() {
        searchAccount(); // Reusing search logic for display
    }

    // --- Persistence Methods (File Handling) ---

    private static void saveData() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(accounts);
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private static void loadData() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            accounts = (HashMap<String, Account>) ois.readObject();
            System.out.println("Existing account data loaded from storage.");
        } catch (Exception e) {
            System.out.println("Starting with clean database (No existing data).");
        }
    }
}
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String savedUser = null;
        String savedPassword = null;
        double balance = 0.0;

        while (true) {
            System.out.println("\n=== WELCOME TO THE ATM ===");
            System.out.println("1. Create account");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose: ");
            int mainChoice = input.nextInt();
            input.nextLine();

            if (mainChoice == 1) {
                System.out.println("Create username:");
                savedUser = input.nextLine();
                System.out.println("Create password:");
                savedPassword = input.nextLine();
                System.out.println("✅ Account created successfully!");

            } else if (mainChoice == 2) {
                if (savedUser == null) {
                    System.out.println("⚠️ No account found! Please create one first.");
                    continue;
                }

                System.out.print("Enter your username: ");
                String username = input.nextLine();
                System.out.print("Enter your password: ");
                String password = input.nextLine();

                if (username.equals(savedUser) && password.equals(savedPassword)) {
                    System.out.println("✅ Logged in successfully");
                    System.out.println("Welcome " + username);


                    while (true) {
                        System.out.println("===OPERATIONS===");
                        System.out.println("Deposit");
                        System.out.println("Withdraw");
                        System.out.println("View Balance");
                        System.out.println("Exit");
                        int choice = input.nextInt();
                        input.nextLine();

                        if (choice == 1) {
                            System.out.print("How much do you want to deposit: ");
                            double deposit = input.nextDouble();
                            input.nextLine();
                            if (deposit > 0) {
                                balance += deposit;
                                System.out.println("You have deposited " + deposit + " PLN");
                            } else {
                                System.out.println("Amount must be positive!!!");
                            }

                        } else if (choice == 2) {
                            System.out.print("How much do you want to withdraw: ");
                            double withdraw = input.nextDouble();
                            input.nextLine();
                            if (withdraw > 0 && withdraw <= balance) {
                                balance -= withdraw;
                                System.out.println("You have withdrawn " + withdraw + " PLN");
                            } else if (withdraw > balance) {
                                System.out.println("Insufficient balance!!!");
                            } else {
                                System.out.println("Amount must be positive!!!");
                            }

                        } else if (choice == 3) {
                            System.out.println("Your balance is " + balance + " PLN");

                        } else if (choice == 4) {
                            System.out.println("Logging out...");
                            break;
                        } else {
                            System.out.println("Invalid choice!");
                        }
                    }

                } else {
                    System.out.println("❌ Wrong username or password!");
                }

            } else if (mainChoice == 3) {
                System.out.println("Exiting...");
                return;

            } else {
                System.out.println("Invalid choice!");
            }
        }
    }
}
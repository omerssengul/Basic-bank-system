import java.util.Scanner;
public class main2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String savedUser = null;
        String savedPassword = null;
        double balance = 0.0;

        while (true) {
            System.out.println("\n=== WELCOME TO THE ATM===");
            System.out.println("1. Create account");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose: ");
            int mainChoice = input.nextInt();
            input.nextLine();

            if(mainChoice == 1){
                System.out.println("Create username");
                savedUser = input.nextLine();
                System.out.println("Create password");
                savedPassword = input.nextLine();
                System.out.println("✅ Account created successfully");
            }else if (mainChoice == 2){
                System.out.println("Enter your username: ");
                String username = input.nextLine();

                System.out.println("Enter your password: ");
                String password = input.nextLine();

                if (username.equals(savedUser) && password.equals(savedPassword)) {
                    System.out.println("✅ Logged in successfully");
                    System.out.println("Welcome " + username);
                }else if (mainChoice == 3){
                    System.out.println("Exiting...");
                    return;
                }else if (!username.equals(savedUser) || !password.equals(savedPassword)) {
                    System.out.println("❌ Wrong username or password.");
                }while (true) {
                    System.out.println("===OPERATIONS===");
                    System.out.println("Deposit");
                    System.out.println("Withdraw");
                    System.out.println("View Balance");
                    System.out.print("Choose: ");
                    int choice = input.nextInt();
                    input.nextLine();
                    if (choice == 1){
                        System.out.println("How much do you want to deposit?");
                        double deposit = input.nextDouble();
                        input.nextLine();


                    }
                }



            }

        }
            }
        }
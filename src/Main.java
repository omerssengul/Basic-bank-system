import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String correctUser = "Omer123";
        String correctPassword = "Omer123!";

        System.out.print("Enter your username: ");
        correctUser = input.nextLine();
        System.out.print("Enter your password: ");
        correctPassword = input.nextLine();
        if (correctUser.equals(correctUser) && correctPassword.equals(correctPassword)) {
            System.out.println("Logged in as " + correctUser);
            System.out.println("Welcome " + correctUser);

            double balance = 0.0;

            while (true) {
                System.out.println("\nPlease make choice(1-Deposit, 2-Withdraw, 3-Balance, 4-Exit: ");
                int choice = input.nextInt();
                if (choice == 1) {
                    System.out.println("How much dou you want to deposit: ");
                    double deposit = input.nextDouble();
                    input.nextLine();
                    if (deposit > 0){
                        balance += deposit;
                        System.out.println("You have deposited " + deposit + "PLN");
                    }else {
                        System.out.println("Amount must be positive!!!");
                    }
                }else if (choice == 2) {
                    System.out.println("How much do you want to withdraw: ");
                    double withdraw = input.nextDouble();
                    input.nextLine();
                    if (withdraw >0 && withdraw < balance) {
                        balance -= withdraw;
                        System.out.println("You have withdraw " + withdraw + "PLN");
                    }else if (withdraw > balance)  {
                        System.out.println("Insufficient balance!!!");
                    }else if (withdraw < 0){
                        System.out.println("Amount must be positive!!!");
                    }
                }else if (choice == 3) {
                    System.out.println("Your balance is " + balance + "PLN");
                }else if (choice == 4) {
                    System.out.println("Exiting, Goodbye.");
                    return;
                }
            }
        }
    }
}
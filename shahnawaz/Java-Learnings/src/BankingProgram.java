import java.util.Scanner;

public class BankingProgram {
    static Scanner scanner = new Scanner(System.in);
    public static void main (String[] args){
        //Java Banking Program

        //Declare Variable
        double balance = 0;
        boolean isRunning = true;
        int choice;

        while (isRunning) {

            //Display Menu
            System.out.println("*******************");
            System.out.println("Banking Program");
            System.out.println("*******************");
            System.out.println("1. Show Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.println("*******************");

            //Get and Process Users Choice
            System.out.print("Enter your Choice (1-4): ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1 -> showBalance(balance);
                case 2 -> System.out.println("DEPOSIT");
                case 3 -> System.out.println("WITHDRAW");
                case 4 -> isRunning = false;
                default -> System.out.println("INVALID CHOICE");
            }

        }
        // showBalance()

        // deposit()

        // withdraw()

        // EXIT Message
        scanner.close();
    }

    static void showBalance(double balance) {
        System.out.printf("$%.2f\n", balance);
    }
    static double deposit() {
        double amount;
        System.out.print("Enter an amount to be deposited: ");
        amount = scanner.nextDouble();
        return 0;
    }
}

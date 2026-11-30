import java.util.Scanner;

public class BankApp {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Bank myBank = new Bank("Laiba Zeb", 1025, 5000);

        int choice;

        do {
            System.out.println("\n===== BANK MENU =====");
            System.out.println("1. Show Account Details");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {

                case 1:
                    myBank.printAccount();
                    break;

                case 2:
                    System.out.print("Enter deposit amount: ");
                    double deposit = input.nextDouble();
                    myBank.addMoney(deposit);
                    break;

                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    double withdraw = input.nextDouble();
                    myBank.takeMoney(withdraw);
                    break;

                case 4:
                    myBank.printBalance();
                    break;

                case 5:
                    System.out.println("Thank you for using our bank!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again!");
            }

        } while (choice != 5);

        input.close();
    }
}
import java.util.Scanner;
import models.Customer;
import models.Account;
import services.CustomerService;
import services.AccountService;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CustomerService customerService = new CustomerService();
        AccountService accountService = new AccountService();

        while (true) {
            System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Customer");
            System.out.println("2. Create Account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Transfer");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    sc.nextLine(); // clear buffer
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter phone: ");
                    String phone = sc.nextLine();
                    System.out.print("Enter email: ");
                    String email = sc.nextLine();

                    Customer customer = new Customer(name, email, phone);

                    customerService.addCustomer(customer);
                    break;

                case 2:
                    System.out.print("Enter customer ID: ");
                    int customerId = sc.nextInt();

                    System.out.print("Enter account type (savings/current): ");
                    String type = sc.next();

                    System.out.print("Enter initial balance: ");
                    double balance = sc.nextDouble();

                    Account account = new Account(customerId, type, balance);
                    accountService.createAccount(account);

                    break;

                case 3:
                    System.out.print("Enter account number: ");
                    int acc1 = sc.nextInt();
                    System.out.print("Enter amount to deposit: ");
                    double depAmt = sc.nextDouble();

                    accountService.deposit(acc1, depAmt);
                    break;

                case 4:
                    System.out.print("Enter account number: ");
                    int acc2 = sc.nextInt();
                    System.out.print("Enter amount to withdraw: ");
                    double wAmt = sc.nextDouble();

                    accountService.withdraw(acc2, wAmt);
                    break;

                case 5:
                    System.out.print("Enter sender account number: ");
                    int sender = sc.nextInt();
                    System.out.print("Enter receiver account number: ");
                    int receiver = sc.nextInt();
                    System.out.print("Enter amount: ");
                    double tAmt = sc.nextDouble();

                    accountService.transfer(sender, receiver, tAmt);
                    break;

                case 6:
                    System.out.println("Thank you for using the system.");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }

    }
}

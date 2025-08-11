package Bank;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Bank Simulation Application ");
        BankAccounts bankAccounts = new BankAccounts();

        while(true){
            System.out.println("Enter choice ");
            System.out.println("""
                    1. createbankaccount
                    2. deposit
                    3. withdraw
                    4. showaccounthistory
                    5. exit
                    """);
            String choice = sc.nextLine().trim().toLowerCase();
            switch(choice){
                case "createbankaccount" -> {
                    System.out.println("Enter the username");
                    String username = sc.nextLine();
                    System.out.println("Enter the password");
                    String password = sc.nextLine();
                    Users users = new Users();
                    users.setUsername(username);
                    users.setPassword(password);

                    bankAccounts.createBankAccount(users);
                }

                case "deposit" -> {

                    System.out.println("Enter the username ");
                    String username = sc.nextLine();
                    if (!bankAccounts.hasAccount(username)) {
                        System.out.println("No account found for this user. Please create one first.");
                        break;
                    }
                    System.out.println("Enter Account number :");
                    long accountnumber = sc.nextLong();
                    sc.nextLine();
                    System.out.println("Enter amount to deposit ");
                    double amount = sc.nextDouble();
                    sc.nextLine();

                    bankAccounts.deposit(username,accountnumber,amount);
                }
                case "withdraw" -> {
                    System.out.println("Enter the username ");
                    String username = sc.nextLine();
                    if (!bankAccounts.hasAccount(username)) {
                        System.out.println("No account found for this user. Please create one first.");
                        break;
                    }
                    System.out.println("Enter Account number :");
                    long accountnumber = sc.nextLong();
                    sc.nextLine();
                    System.out.println("Enter amount to Withdraw ");
                    double amount = sc.nextDouble();
                    sc.nextLine();

                    bankAccounts.withdraw(username,accountnumber,amount);
                }
                case "showaccounthistory" -> {
                    System.out.println("Enter Username ");
                    String username = sc.nextLine();
                    if (!bankAccounts.hasAccount(username)) {
                        System.out.println("No account found for this user. Please create one first.");
                        break;
                    }
                    System.out.println("Enter accountnumber ");
                    long accountnumber = sc.nextLong();
                    sc.nextLine();

                    bankAccounts.accountHistory(username,accountnumber);
                }
                case "exit" -> {
                    System.out.println("Thank You for using Bank");
                    return;
                }
                default -> System.out.println("Enter the correct choice ");
            }

        }

    }
}

package BankingApp;//Build a command-line application that simulates a simple banking system.
// The system should allow for the creation of different types of bank accounts
// and basic transactions like deposits and withdrawals.
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;


class Transaction{
    private String transactionType;
    private double amount;
    private String timestamp;

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public Transaction(String transactionType, double amount, String timestamp){
        this.setAmount(amount);
       this.setTransactionType(transactionType);
        this.setTimestamp(timestamp);
    }

    @Override
    public String toString() {
        return ("Type: "+this.getTransactionType()+
                " Amount: "+this.getAmount()+
                " Time: "+this.getTimestamp());
    }
}

class Account{
    private String accountHolderName;

    private double balance;

    private Transaction[] historicalTransaction = new Transaction[10];
    private int transactionCount = 0; // Add this counter
    private int accountNumber;

    //An array of Transaction objects to
    // store the history of the last 10 transactions

    //private Transaction[] historicalTransaction=new Transaction[10];

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public static int getTotalAccountsCreated() {
        return totalAccountsCreated;
    }

    public static void setTotalAccountsCreated(int totalAccountsCreated) {
        Account.totalAccountsCreated = totalAccountsCreated;
    }

    public Transaction[] getHistoricalTransaction() {
        return historicalTransaction;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void addToTransaction(Transaction transaction) {
        if (transactionCount < historicalTransaction.length) {
            historicalTransaction[transactionCount] = transaction;
            transactionCount++;
        } else {
            // Optional: Handle the case where the history is full
            System.out.println("Transaction history is full.");
        }
    }

    private static  int totalAccountsCreated;

    Account(){
        //totalAccountsCreated++;
        setTotalAccountsCreated(getTotalAccountsCreated()+1);

    }

    Account(String accountHolderName,double balance){
        int newAccountNumber = getTotalAccountsCreated() + 1;
        this.setAccountNumber(newAccountNumber);
        this.setAccountHolderName(accountHolderName);// = accountHolderName;
        this.setBalance(balance);

        setTotalAccountsCreated(getTotalAccountsCreated()+1);

    }

    public void deposit(double amount){

        if(amount>0) {
            this.setBalance(this.getBalance() + amount);

            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");
            addToTransaction(new Transaction("Deposit",
                    amount, now.format(formatter)));
        }
        else{
            System.out.println("Invalid Deposit Amount!");
        }

    }

    public void withdraw(double amount){
        if(this.getBalance()>=amount && amount>0){
            this.setBalance(this.getBalance()-amount);
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");
            addToTransaction(new Transaction("Withdraw",
                    amount, now.format(formatter)));

        }
        else if(this.getBalance()<amount){
            System.out.println("Not Enough Balance!!");
        }
        else
            System.out.println("Invalid Withdrawal Amount!!");
    }

    public void printTransactionHistory(){
        System.out.println("--- Transaction History for " + this.accountHolderName + " ---");
        for (Transaction transaction : this.historicalTransaction) {
            if (transaction != null) { // Add this check
                System.out.println(transaction.toString());
            }
        }
        System.out.println("------------------------------------------");
    }



    @Override
    public String toString() {
        return ("Transaction Summary: "+"Balance: "+this.getBalance());
    }
}





public class Bank{
    private static int currentIndex = 0;
    public static void main(String[] args) {
        Account[] accountArray = new Account[100];

        //StringBuilder sbOption = new StringBuilder();
        Scanner scanner = new Scanner(System.in);

        int option;
        do {
            System.out.println("\n"+"Welcome to India Bank!");

            System.out.println("Please choose your Option:");
            System.out.println("1. Create a new Account");
            System.out.println("2. Deposit Money into Account");
            System.out.println("3. Withdraw Money from the Account");
            System.out.println("4. View Transaction History for an Account");
            System.out.println("5. View Total Number of accounts created");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            option = Integer.parseInt(scanner.nextLine());

            switch (option){
                case 1: {
                    System.out.print("Enter your name: ");
                    String accountHolername = scanner.nextLine();
                    Account account = new Account(accountHolername,0);
                    accountArray[currentIndex]=  account;
                    currentIndex++;
                    System.out.println("Account Created! Your New Account Number is:- "
                            + account.getAccountNumber());
                    break;
                }

                case 2: {

                    // 1. Declare a variable to control the loop
                    String anotherDeposit;

                    do {
                        // It's important to ask for the account number INSIDE the loop
                        // so the user can choose a different account for the next transaction.
                        System.out.print("Please enter the account number: ");
                        int accountNumber = scanner.nextInt();
                        scanner.nextLine(); // Consume the leftover newline character

                        // It's good practice to check if the account number is a valid index
                        if (accountNumber > 0 && accountNumber <= accountArray.length) {
                            // Now check if the account at that index exists
                            if (accountArray[accountNumber - 1] != null) {
                                System.out.print("Enter the amount to be deposited: ");
                                double toDeposit = scanner.nextDouble();
                                scanner.nextLine(); // Consume newline

                                accountArray[accountNumber - 1].deposit(toDeposit);
                                System.out.println("Deposit successful!");

                                System.out.print("Do you want to see your new balance? (y/n): ");
                                String choice = scanner.nextLine();

                                if (choice.equalsIgnoreCase("Y")) {
                                    double balance = accountArray[accountNumber - 1].getBalance();
                                    System.out.println("Current account balance is: " + balance);
                                }
                            } else {
                                // This runs if the array slot is empty (null)
                                System.out.println("Account Not Found! Please create an account first.");
                            }
                        } else {
                            // This runs if the user enters 0, a negative number, or a number too large
                            System.out.println("Invalid Account Number!");
                        }

                        // 2. Ask the user if they want to repeat the action
                        System.out.print("\nDo you want to make another deposit? (y/n): ");
                        anotherDeposit = scanner.nextLine();
                        // 3. The loop continues as long as the user types 'y' or 'Y'
                    } while (anotherDeposit.equalsIgnoreCase("y"));



                    break;

                }

                case 3: {

                    String anotherWithdrawal;

                    do {
                        System.out.print("Enter your Account Number: ");
                        int accountNumber = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("Enter amount to be withdrawn: ");
                        double withdrawAmount = scanner.nextInt();
                        scanner.nextLine();

                        if (accountNumber>0 && accountNumber<accountArray.length) {
                            if (accountArray[accountNumber - 1] != null) {
                                accountArray[accountNumber - 1].withdraw(withdrawAmount);
                                System.out.print("Do you wish to know your current balance?(y/n)");
                                String choice = scanner.nextLine();
                                if (choice.equalsIgnoreCase("Y")) {
                                    System.out.println(accountArray[accountNumber - 1].getBalance());
                                }

                            } else {
                                System.out.println("Account Number not found");
                            }
                        }
                        else{
                            System.out.println("Enter a valid Account Number !");
                        }

                        System.out.print("Do you wish to make another Withdrawal?(y/n) :");
                        anotherWithdrawal = scanner.nextLine();


                    }while(anotherWithdrawal.equalsIgnoreCase("Y"));

                    break;
                }

                case  4:{
                    String retry;
                    do {
                        System.out.print("Enter account number:- ");
                        int accountNumber = scanner.nextInt();
                        scanner.nextLine();
                        if(accountNumber>0 && accountNumber< accountArray.length){
                            if(accountArray[accountNumber-1]!=null){
                                accountArray[accountNumber-1].printTransactionHistory();
                            }
                            else{
                                System.out.println("Account Number not Found!");
                            }

                        }
                        else
                            System.out.println("Enter valid Account Number!");

                        System.out.println("Do you want to retry/ reprint?(y/n): ");
                        retry= scanner.nextLine();
                    }while (retry.equalsIgnoreCase("y"));
                    break;
                }

                case 5: {
                    System.out.println("Total Number of accounts created: " + (currentIndex));
                    break;
                }
            }

        } while (option != 6);
        scanner.close();

    }

}

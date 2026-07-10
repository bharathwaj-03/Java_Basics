package com.bharathwaj.BankMgst;
import java.util.*;

 interface BankOperations {

    void deposit(double amount) ;

    void withdraw(double amount) ;

    void checkBalance();
}



 class Customer {

    private String customerId;
    private String customerName;

    public Customer(String customerId, String customerName) {
        this.customerId = customerId;
        this.customerName = customerName;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    @Override
    public String toString() {
        return "Customer ID : " + customerId +
                "\nCustomer Name : " + customerName;
    }
}
 abstract class Account implements BankOperations {

    protected final String BANK_NAME = "ABC BANK";

    private static int transactionCount = 0;

    private int accountNumber;
    private double balance;
    private Customer customer;

    public Account(int accountNumber, double balance, Customer customer) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.customer = customer;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public Customer getCustomer() {
        return customer;
    }

    public double getBalance() {
        return balance;
    }

    protected void setBalance(double balance) {
        this.balance = balance;
    }

    public static int getTransactionCount() {
        return transactionCount;
    }

    @Override
    public void deposit(double amount) {

        if (amount <= 0)
            System.out.println("Deposit amount must be greater than zero.");

        balance += amount;
        transactionCount++;

        System.out.println("Deposit Successful");
        System.out.println("Updated Balance : " + balance);
    }

    // Method Overloading
    public void deposit(double amount, String remark)  {

        deposit(amount);
        System.out.println("Remark : " + remark);
    }

    public void deposit(double amount, String remark, String mode)
             {

        deposit(amount);
        System.out.println("Remark : " + remark);
        System.out.println("Mode : " + mode);
    }

    @Override
    public void checkBalance() {

        System.out.println("Current Balance : " + balance);
    }

    public abstract double calculateInterest();

    @Override
    public abstract void withdraw(double amount) ;

    @Override
    public String toString() {

        return "---------------------------------\n" +
                BANK_NAME +
                "\n---------------------------------\n" +
                customer +
                "\nAccount Number : " + accountNumber +
                "\nBalance : " + balance;
    }
}

 class SavingsAccount extends Account {

    private final double MINIMUM_BALANCE = 1000;
    private final double INTEREST_RATE = 0.04;

    public SavingsAccount(int accountNumber, double balance, Customer customer) {
        super(accountNumber, balance, customer);
    }

    @Override
    public void withdraw(double amount)  {

        if (amount <= 0) {
            System.out.println("Withdrawal amount must be greater than zero.");

        }

        if (getBalance() - amount < MINIMUM_BALANCE) {

            System.out.println("Cannot withdraw. Minimum balance of ₹1000 must be maintained.");
        }

        setBalance(getBalance() - amount);

        System.out.println("Withdrawal Successful");
        System.out.println("Updated Balance : " + getBalance());
    }

    @Override
    public double calculateInterest() {

        return getBalance() * INTEREST_RATE;
    }

    @Override
    public String toString() {

        return super.toString() +
                "\nAccount Type : Savings" +
                "\nInterest Rate : 4%";
    }
}

 class CurrentAccount extends Account {

    private final double OVERDRAFT_LIMIT = 10000;
    private final double INTEREST_RATE = 0.02;

    public CurrentAccount(int accountNumber, double balance,
                          Customer customer) {

        super(accountNumber, balance, customer);
    }

    @Override
    public void withdraw(double amount)  {

        if (amount <= 0) {
            System.out.println("Withdrawal amount must be greater than zero.");
        }

        if (amount > (getBalance() + OVERDRAFT_LIMIT)) {

            System.out.println(
                    "Withdrawal exceeds overdraft limit.");
        }

        setBalance(getBalance() - amount);

        System.out.println("Withdrawal Successful");
        System.out.println("Updated Balance : " + getBalance());
    }

    @Override
    public double calculateInterest() {

        return getBalance() * INTEREST_RATE;
    }

    @Override
    public String toString() {

        return super.toString() +
                "\nAccount Type : Current" +
                "\nOverdraft Limit : ₹" + OVERDRAFT_LIMIT +
                "\nInterest Rate : 2%";
    }
}

 class FixedDepositAccount extends Account {

    private double interestRate;
    private int maturityYears;
    private boolean matured;

    public FixedDepositAccount(int accountNumber,
                               double balance,
                               Customer customer,
                               double interestRate,
                               int maturityYears,
                               boolean matured) {

        super(accountNumber, balance, customer);

        this.interestRate = interestRate;
        this.maturityYears = maturityYears;
        this.matured = matured;
    }

    @Override
    public void withdraw(double amount)  {

        if (!matured) {
            System.out.println(
                    "Premature withdrawal is not allowed.");
        }

        if (amount > getBalance()) {
            System.out.println(
                    "Insufficient balance.");
        }

        setBalance(getBalance() - amount);

        System.out.println("Withdrawal Successful");
        System.out.println("Updated Balance : " + getBalance());
    }

    @Override
    public double calculateInterest() {

        return getBalance() * interestRate * maturityYears;
    }

    public void setMatured(boolean matured) {
        this.matured = matured;
    }

    public boolean isMatured() {
        return matured;
    }

    @Override
    public String toString() {

        return super.toString() +
                "\nAccount Type : Fixed Deposit" +
                "\nInterest Rate : " + (interestRate * 100) + "%" +
                "\nMaturity Years : " + maturityYears +
                "\nMatured : " + matured;
    }
}
public class BankManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("======================================");
        System.out.println("      ABC BANK MANAGEMENT SYSTEM");
        System.out.println("======================================");

        // -------------------------------
        // Customer Registration
        // -------------------------------
        System.out.print("Enter Customer ID : ");
        String customerId = sc.nextLine();

        System.out.print("Enter Customer Name : ");
        String customerName = sc.nextLine();

        Customer customer = new Customer(customerId, customerName);

        System.out.println("\nCustomer Registered Successfully");

        // -------------------------------
        // Account Creation
        // -------------------------------
        System.out.print("\nEnter Account Number : ");
        int accountNumber = sc.nextInt();

        System.out.println("\nSelect Account Type");
        System.out.println("1. Savings");
        System.out.println("2. Current");
        System.out.println("3. Fixed Deposit");
        System.out.print("Choice : ");

        int choice = sc.nextInt();

        System.out.print("Enter Opening Balance : ");
        double balance = sc.nextDouble();

        // Runtime Polymorphism
        Account account = null;

        switch (choice) {

            case 1:
                account = new SavingsAccount(accountNumber,
                        balance,
                        customer);
                break;

            case 2:
                account = new CurrentAccount(accountNumber,
                        balance,
                        customer);
                break;

            case 3:

                System.out.print("Enter Interest Rate (Example 0.07): ");
                double rate = sc.nextDouble();

                System.out.print("Enter Maturity Years : ");
                int years = sc.nextInt();

                account = new FixedDepositAccount(
                        accountNumber,
                        balance,
                        customer,
                        rate,
                        years,
                        false);

                break;

            default:
                System.out.println("Invalid Choice");
                System.exit(0);
        }

        System.out.println("\nAccount Created Successfully");

        // -------------------------------
        // Deposit
        // -------------------------------

            System.out.print("\nEnter Deposit Amount : ");
            double depositAmount = sc.nextDouble();

            account.deposit(depositAmount);



        // -------------------------------
        // Withdraw
        // -------------------------------

            System.out.print("\nEnter Withdrawal Amount : ");
            double withdrawAmount = sc.nextDouble();

            account.withdraw(withdrawAmount);


        // -------------------------------
        // Search Account
        // -------------------------------
        System.out.print("\nEnter Account Number to Search : ");
        int search = sc.nextInt();

        if (account.getAccountNumber() == search) {

            System.out.println("Account Found");

        } else {

            System.out.println("Account Not Found");
        }

        // -------------------------------
        // Interest
        // -------------------------------
        double interest = account.calculateInterest();

        System.out.println("\nInterest Calculated Successfully");
        System.out.println("Yearly Interest : " + interest);

        // -------------------------------
        // Account Details
        // -------------------------------
        System.out.println("\n========== ACCOUNT DETAILS ==========");
        System.out.println(account);

        // -------------------------------
        // Transaction Receipt
        // -------------------------------
        System.out.println("\n========== TRANSACTION RECEIPT ==========");

        System.out.println("Bank : ABC BANK");
        System.out.println("Customer : " + customer.getCustomerName());
        System.out.println("Account Number : " + account.getAccountNumber());
        System.out.println("Current Balance : " + account.getBalance());
        System.out.println("Transactions : " + Account.getTransactionCount());

        System.out.println("========================================");

        sc.close();

    }
}

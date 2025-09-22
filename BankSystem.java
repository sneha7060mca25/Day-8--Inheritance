// Superclass
class BankAccount {
    String accountNumber;
    double balance;
// Constructor
    BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
// Display common info
    void displayInfo() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: $" + balance);
    }
}
// Subclass 1: SavingsAccount
class SavingsAccount extends BankAccount {
    double interestRate;
SavingsAccount(String accountNumber, double balance, double interestRate) {
        super(accountNumber, balance);
        this.interestRate = interestRate;
    }
 void displayAccountType() {
        System.out.println("Account Type: Savings Account");
        displayInfo();
        System.out.println("Interest Rate: " + interestRate + "%");
    }
}

// Subclass 2: CheckingAccount
class CheckingAccount extends BankAccount {
    double withdrawalLimit;

CheckingAccount(String accountNumber, double balance, double withdrawalLimit) {
super(accountNumber, balance);
this.withdrawalLimit = withdrawalLimit;
    }

void displayAccountType() {
System.out.println("Account Type: Checking Account");
displayInfo();
System.out.println("Withdrawal Limit: $" + withdrawalLimit);
    }
}

// Subclass 3: FixedDepositAccount
class FixedDepositAccount extends BankAccount {
int maturityPeriod; // in months

FixedDepositAccount(String accountNumber, double balance, int maturityPeriod) {
super(accountNumber, balance);
this.maturityPeriod = maturityPeriod;
    }

void displayAccountType() {
System.out.println("Account Type: Fixed Deposit Account");
displayInfo();
System.out.println("Maturity Period: " + maturityPeriod + " months");
    }
}

// Main class to test the system
public class BankSystem {
public static void main(String[] args) {
        // Create objects of each account type
        SavingsAccount savings = new SavingsAccount("SA123", 5000.0, 3.5);
        CheckingAccount checking = new CheckingAccount("CA456", 3000.0, 1000.0);
        FixedDepositAccount fixed = new FixedDepositAccount("FD789", 10000.0, 12);

        // Display each account's type and details
        System.out.println("---- Savings Account Details ----");
        savings.displayAccountType();

        System.out.println("\n---- Checking Account Details ----");
        checking.displayAccountType();

        System.out.println("\n---- Fixed Deposit Account Details ----");
        fixed.displayAccountType();
    }
}

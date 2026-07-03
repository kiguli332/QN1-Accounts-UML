public class BankTest {
    public static void main(String[] args) {
        Customer cust = new Customer("John Doe");

        SavingsAccount savings = new SavingsAccount("SAV001", 1000.0, 5.0);
        CurrentAccount current = new CurrentAccount("CUR001", 500.0, 200.0);

        cust.addAccount(savings);
        cust.addAccount(current);

        savings.deposit(200);
        savings.addInterest();

        current.withdraw(600); // Uses overdraft

        System.out.println(savings.generateStatement());
        System.out.println(current.generateStatement());
        System.out.println("Total worth: " + cust.totalWorth());
    }
}


    public class Main {
    public static void main(String[] args) {

        BankAccount account =
            new BankAccount("12345", "Aboode", 1000);

        account.deposit(500);
        account.withdraw(200);
        account.printDetails();
    }
}


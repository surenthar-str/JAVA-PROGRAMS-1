public class BankingTransactions {

    static class Account {
        private final String holder;
        private double balance;

        Account(String holder, double balance) {
            this.holder = holder;
            this.balance = balance;
        }

        void transfer(double amount, Account to) {
            transfer(amount, to, "Normal transfer");
        }

        void transfer(double amount, Account to, boolean notifyBySms) {
            String remark = notifyBySms ? "SMS notification requested"
                                        : "SMS notification not requested";
            transfer(amount, to, remark);
        }

        void transfer(Account to, double amount) {
            transfer(amount, to);
        }

        void transfer(double amount, Account to, String remark) {
            if (amount <= 0) {
                System.out.println("Transfer amount must be positive.");
                return;
            }

            if (balance < amount) {
                System.out.println("Not enough balance in " + holder + "'s account.");
                return;
            }

            balance -= amount;
            to.balance += amount;

            System.out.println("Transaction successful: Rs. " + amount
                    + " from " + holder + " to " + to.holder
                    + " | " + remark);
        }

        void display() {
            System.out.println(holder + " balance: Rs. " + balance);
        }
    }

    public static void main(String[] args) {
        Account acc1 = new Account("Arun", 10000);
        Account acc2 = new Account("Bala", 5000);

        acc1.transfer(1000, acc2);
        acc1.transfer(500, acc2, "College fee");
        acc2.transfer(200, acc1, true);

        acc1.transfer(acc2, 100);

        System.out.println("\nFinal balances:");
        acc1.display();
        acc2.display();
    }
}

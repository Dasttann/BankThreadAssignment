public class DriverMain {
    public static void main(String[] args) throws InterruptedException {
        Bank bank = new Bank(500);

        ThreadWithdrawal[] withdrawThreads = new ThreadWithdrawal[4];
        ThreadDeposit[] depositThreads = new ThreadDeposit[4];

        for (int i = 0; i < 4; i++) {
            withdrawThreads[i] = new ThreadWithdrawal(bank, "Withdrawer" + (i+1), 100);
        }

        for (int i = 0; i < 4; i++) {
            depositThreads[i] = new ThreadDeposit(bank, "Depositor" + (i+1), 50);
        }

        for (int i = 0; i < 4; i++) {
            withdrawThreads[i].start();
        }
        for (int i = 0; i < 4; i++) {
            depositThreads[i].start();
        }

        for (int i = 0; i < 4; i++) {
            withdrawThreads[i].join();
            depositThreads[i].join();
        }

        System.out.println("Final balance: $" + bank.getBalance());
    }
}

public class Account {
    private int balance;

    public Account(int initialBalance) {
        this.balance = initialBalance;
    }

    public synchronized void deposit(int amount) {
        balance += amount;
        System.out.println(Thread.currentThread().getName() +
                " пополнил на " + amount + " | Баланс: " + balance);
        notifyAll();
    }

    public synchronized void withdrawWhenAvailable(int amount) throws InterruptedException {
        System.out.println(Thread.currentThread().getName() +
                " пытается снять " + amount + " (баланс: " + balance + ")");

        while (balance < amount) {
            System.out.println(Thread.currentThread().getName() +
                    " ждет... нужно " + amount + ", а есть " + balance);
            wait();
        }

        balance -= amount;
        System.out.println(Thread.currentThread().getName() +
                " снял " + amount + " | Остаток: " + balance);
    }

    public synchronized int getBalance() {
        return balance;
    }
}
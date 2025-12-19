import java.util.Random;

public class ExperimentalAccount {
    private Account account;
    private Random random = new Random();

    public ExperimentalAccount(int initialBalance) {
        this.account = new Account(initialBalance);
    }


    public void experiment1() throws InterruptedException {
        System.out.println("\n=== ЭКСПЕРИМЕНТ 1: Один клиент ждет пополнения ===");

        // Поток для пополнения
        Thread depositThread = new Thread(() -> {
            try {
                for (int i = 0; i < 5; i++) {
                    int amount = random.nextInt(50) + 1;
                    account.deposit(amount);
                    Thread.sleep(300);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }, "Пополнение");


        Thread withdrawThread = new Thread(() -> {
            try {
                account.withdrawWhenAvailable(150);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }, "Клиент-1");

        withdrawThread.start();
        Thread.sleep(100);
        depositThread.start();

        depositThread.join();
        withdrawThread.join();

        System.out.println("Итоговый баланс: " + account.getBalance());
    }


    public void experiment2() throws InterruptedException {
        System.out.println("\n=== ЭКСПЕРИМЕНТ 2: Три клиента ждут пополнения ===");


        Thread depositThread = new Thread(() -> {
            try {
                for (int i = 0; i < 10; i++) {
                    int amount = random.nextInt(40) + 10;
                    account.deposit(amount);
                    Thread.sleep(200);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }, "Пополнение");


        Thread client1 = new Thread(() -> {
            try {
                account.withdrawWhenAvailable(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }, "Клиент-1 (100)");

        Thread client2 = new Thread(() -> {
            try {
                account.withdrawWhenAvailable(150);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }, "Клиент-2 (150)");

        Thread client3 = new Thread(() -> {
            try {
                account.withdrawWhenAvailable(80);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }, "Клиент-3 (80)");


        client1.start();
        client2.start();
        client3.start();
        Thread.sleep(100);


        depositThread.start();

        depositThread.join();
        client1.join();
        client2.join();
        client3.join();

        System.out.println("Итоговый баланс: " + account.getBalance());
    }


    public void experiment3() throws InterruptedException {
        System.out.println("\n=== ЭКСПЕРИМЕНТ 3: Разная скорость операций ===");

        account = new Account(0); // Начинаем с нуля


        Thread fastDeposit = new Thread(() -> {
            try {
                for (int i = 0; i < 20; i++) {
                    int amount = random.nextInt(30) + 5;
                    account.deposit(amount);
                    Thread.sleep(50); // Быстро
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }, "Быстрое пополнение");


        Thread slowWithdraw = new Thread(() -> {
            try {
                for (int i = 0; i < 3; i++) {
                    account.withdrawWhenAvailable(100);
                    Thread.sleep(500); // Медленно
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }, "Медленное снятие");

        fastDeposit.start();
        Thread.sleep(200);
        slowWithdraw.start();

        fastDeposit.join();
        slowWithdraw.join();

        System.out.println("Итоговый баланс: " + account.getBalance());
    }


    public void experiment4() throws InterruptedException {
        System.out.println("\n=== ЭКСПЕРИМЕНТ 4: Множество операций ===");

        account = new Account(200);


        Thread[] depositors = new Thread[3];
        for (int i = 0; i < depositors.length; i++) {
            depositors[i] = new Thread(() -> {
                try {
                    for (int j = 0; j < 4; j++) {
                        int amount = random.nextInt(60) + 20;
                        account.deposit(amount);
                        Thread.sleep(random.nextInt(200));
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }, "Пополнение-" + (i+1));
        }


        Thread[] withdrawers = new Thread[2];
        for (int i = 0; i < withdrawers.length; i++) {
            withdrawers[i] = new Thread(() -> {
                try {
                    for (int j = 0; j < 3; j++) {
                        int amount = random.nextInt(80) + 40;
                        account.withdrawWhenAvailable(amount);
                        Thread.sleep(random.nextInt(300));
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }, "Снятие-" + (i+1));
        }


        for (Thread t : depositors) t.start();
        for (Thread t : withdrawers) t.start();

       
        for (Thread t : depositors) t.join();
        for (Thread t : withdrawers) t.join();

        System.out.println("Итоговый баланс: " + account.getBalance());
    }
}
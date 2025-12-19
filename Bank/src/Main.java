public class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== ЭКСПЕРИМЕНТЫ С БАНКОВСКИМ СЧЕТОМ ===\n");

        ExperimentalAccount experiments = new ExperimentalAccount(50);


        experiments.experiment1();
        experiments.experiment2();
        experiments.experiment3();
        experiments.experiment4();

        System.out.println("\n=== ВСЕ ЭКСПЕРИМЕНТЫ ЗАВЕРШЕНЫ ===");
    }
}
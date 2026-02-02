public class WorkerTest {
    public static void main(String[] args) {
        Worker w1 = new Worker("Jane", "Doe", "000001", "Ms.", 1990, 20.00);

        System.out.println("Testing 40 hours (Standard):");
        w1.displayWeeklyPay(40);

        System.out.println("\nTesting 50 hours (Overtime):");
        w1.displayWeeklyPay(50);

        System.out.println("\nCSV Export:");
        System.out.println(w1.toCSV());
    }
}

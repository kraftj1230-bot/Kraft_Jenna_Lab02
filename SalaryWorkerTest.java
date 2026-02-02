public class SalaryWorkerTest {
    public static void main(String[] args) {
        // Create a SalaryWorker: $104,000 / 52 = $2000 per week
        SalaryWorker sw = new SalaryWorker("Clark", "Kent", "007", "Mr.", 1978, 0, 104000.0);

        System.out.println("Employee: " + sw.formalName());

        System.out.println("\n--- Test 1: 40 Hours ---");
        sw.displayWeeklyPay(40);

        System.out.println("\n--- Test 2: 60 Hours (Should remain fixed) ---");
        sw.displayWeeklyPay(60);

        System.out.println("\n--- Serialization Tests ---");
        System.out.println("CSV:  " + sw.toCSV());
        System.out.println("JSON: " + sw.toJSON());
        System.out.println("XML: \n" + sw.toXML());
    }
}

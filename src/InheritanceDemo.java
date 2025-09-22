import java.util.ArrayList;

public class InheritanceDemo {
    public static void main(String[] args) {
        ArrayList<Worker> workers = new ArrayList<>();

        workers.add(new Worker("Alice", "Smith", "W001", "Ms.", 1990, 20.0));
        workers.add(new Worker("Bob", "Jones", "W002", "Mr.", 1985, 25.0));
        workers.add(new Worker("Charlie", "Brown", "W003", "Mr.", 1992, 18.5));

        workers.add(new SalaryWorker("Dana", "White", "S001", "Dr.", 1975, 0, 60000));
        workers.add(new SalaryWorker("Evan", "Spangler", "S002", "Mr.", 1988, 0, 80000));
        workers.add(new SalaryWorker("Fiona", "Green", "S003", "Ms.", 1995, 0, 55000));

        int[] weeks = {40, 50, 40};

        for (int i = 0; i < weeks.length; i++) {
            System.out.println("\nWeek " + (i + 1) + " (" + weeks[i] + " hours):");
            for (Worker w : workers) {
                w.displayWeeklyPay(weeks[i]);
            }
        }
    }
}
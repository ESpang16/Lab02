import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SalaryWorkerTest {

    @Test
    public void testCalculateWeeklyPay() {
        SalaryWorker sw = new SalaryWorker("Alice", "Smith", "S001", "Ms.", 1990, 0, 52000);
        assertEquals(1000.0, sw.calculateWeeklyPay(40), 0.01);
        assertEquals(1000.0, sw.calculateWeeklyPay(50), 0.01);
    }

    @Test
    public void testToCSV() {
        SalaryWorker sw = new SalaryWorker("Bob", "Jones", "S002", "Mr.", 1985, 0, 78000);
        String csv = sw.toCSV();
        assertTrue(csv.contains("78000"));
    }

    @Test
    public void testToXML() {
        SalaryWorker sw = new SalaryWorker("Charlie", "Brown", "S003", "Mr.", 1992, 0, 65000);
        String xml = sw.toXML();
        assertTrue(xml.contains("<AnnualSalary>65000.0</AnnualSalary>"));
    }

    @Test
    public void testToJSON() {
        SalaryWorker sw = new SalaryWorker("Dana", "White", "S004", "Dr.", 1975, 0, 90000);
        String json = sw.toJSON();
        assertTrue(json.contains("\"AnnualSalary\": 90000.0"));
    }
}
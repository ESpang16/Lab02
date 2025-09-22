import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class WorkerTest {

    @Test
    public void testCalculateWeeklyPayNoOvertime() {
        Worker w = new Worker("Alice", "Smith", "W001", "Ms.", 1990, 20.0);
        assertEquals(800.0, w.calculateWeeklyPay(40), 0.01);
    }

    @Test
    public void testCalculateWeeklyPayWithOvertime() {
        Worker w = new Worker("Bob", "Jones", "W002", "Mr.", 1985, 25.0);
        // 40 hrs regular = 1000, 10 hrs overtime = 375 → total 1375
        assertEquals(1375.0, w.calculateWeeklyPay(50), 0.01);
    }

    @Test
    public void testToCSV() {
        Worker w = new Worker("Charlie", "Brown", "W003", "Mr.", 1992, 18.5);
        String csv = w.toCSV();
        assertTrue(csv.contains("18.5"));
    }

    @Test
    public void testToXML() {
        Worker w = new Worker("Dana", "White", "W004", "Dr.", 1975, 22.0);
        String xml = w.toXML();
        assertTrue(xml.contains("<HourlyPayRate>22.0</HourlyPayRate>"));
    }

    @Test
    public void testToJSON() {
        Worker w = new Worker("Evan", "Spangler", "W005", "Mr.", 1988, 30.0);
        String json = w.toJSON();
        assertTrue(json.contains("\"HourlyPayRate\": 30.0"));
    }
}
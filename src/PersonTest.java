import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Calendar;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PersonTest {

    Person p1;

    @BeforeEach
    void setUp() {
        p1 = new Person("John", "Doe", "12345", "Mr.", 1990);
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals("John", p1.getFirstName());
        assertEquals("Doe", p1.getLastName());
        assertEquals("12345", p1.getID());
        assertEquals("Mr.", p1.getTitle());
        assertEquals(1990, p1.getYOB());
    }

    @Test
    void testFullName() {
        assertEquals("John Doe", p1.fullName());
    }

    @Test
    void testFormalName() {
        assertEquals("Mr. John Doe", p1.formalName());
    }

    @Test
    void testGetAgeCurrentYear() {
        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
        assertEquals(currentYear - 1990, p1.getAge());
    }

    @Test
    void testGetAgeSpecifiedYear() {
        assertEquals(30, p1.getAge(2020));
    }

    @Test
    void testSetters() {
        p1.setFirstName("Jane");
        p1.setLastName("Smith");
        p1.setTitle("Ms.");
        p1.setYOB(1985);

        assertEquals("Jane", p1.getFirstName());
        assertEquals("Smith", p1.getLastName());
        assertEquals("Ms.", p1.getTitle());
        assertEquals(1985, p1.getYOB());
    }

    @Test
    void testToCSV() {
        assertEquals("John,Doe,12345,Mr.,1990", p1.toCSV());
    }

    @Test
    void testToJSON() {
        String expected = "{\"firstName\":\"John\",\"lastName\":\"Doe\",\"ID\":\"12345\",\"title\":\"Mr.\",\"YOB\":1990}";
        assertEquals(expected, p1.toJSON());
    }

    @Test
    void testToXML() {
        String expected = "<Person><firstName>John</firstName><lastName>Doe</lastName><ID>12345</ID><title>Mr.</title><YOB>1990</YOB></Person>";
        assertEquals(expected, p1.toXML());
    }
}

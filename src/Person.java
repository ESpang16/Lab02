import java.util.Calendar;
public class Person {

    private String firstName;
    private String lastName;
    private final String ID; // immutable
    private String title;
    private int YOB; // Year of birth (1940-2010)

    /**
     * Constructor initializing all fields
     * @param firstName person's first name
     * @param lastName person's last name
     * @param ID unique identifier (immutable)
     * @param title title/prefix (Mr, Ms, Dr, etc.)
     * @param YOB year of birth (1940-2010)
     */
    public Person(String firstName, String lastName, String ID, String title, int YOB) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.ID = ID;
        this.title = title;
        setYOB(YOB); // use setter to validate
    }

    /** Overloaded constructor with only name and ID */
    public Person(String firstName, String lastName, String ID) {
        this(firstName, lastName, ID, "", 2000);
    }

    // ------------------ Getters ------------------ //
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getID() { return ID; }
    public String getTitle() { return title; }
    public int getYOB() { return YOB; }

    // ------------------ Setters ------------------ //
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setTitle(String title) { this.title = title; }
    public void setYOB(int YOB) {
        if (YOB >= 1940 && YOB <= 2010) {
            this.YOB = YOB;
        } else {
            throw new IllegalArgumentException("Year of birth must be 1940-2010.");
        }
    }

    // ------------------ Special Methods ------------------ //
    /** Returns firstName + " " + lastName */
    public String fullName() {
        return firstName + " " + lastName;
    }

    /** Returns title + " " + fullName() */
    public String formalName() {
        return title + " " + fullName();
    }

    /** Calculates age based on current year */
    public int getAge() {
        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
        return currentYear - YOB;
    }

    /** Calculates age for a specified year */
    public int getAge(int year) {
        return year - YOB;
    }

    // ------------------ CSV / JSON / XML ------------------ //
    public String toCSV() {
        return firstName + "," + lastName + "," + ID + "," + title + "," + YOB;
    }

    public String toJSON() {
        return String.format("{\"firstName\":\"%s\",\"lastName\":\"%s\",\"ID\":\"%s\",\"title\":\"%s\",\"YOB\":%d}",
                firstName, lastName, ID, title, YOB);
    }

    public String toXML() {
        return String.format("<Person><firstName>%s</firstName><lastName>%s</lastName><ID>%s</ID><title>%s</title><YOB>%d</YOB></Person>",
                firstName, lastName, ID, title, YOB);
    }

    @Override
    public String toString() {
        return "Person{" + fullName() + ", ID=" + ID + ", title=" + title + ", YOB=" + YOB + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Person)) return false;
        Person other = (Person) obj;
        return ID.equals(other.ID);
    }
}
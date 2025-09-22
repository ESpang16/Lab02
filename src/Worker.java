public class Worker extends Person {
    private double hourlyPayRate;

    public Worker(String firstName, String lastName, String ID, String title, int YOB, double hourlyPayRate) {
        super(firstName, lastName, ID, title, YOB);
        this.hourlyPayRate = hourlyPayRate;
    }

    public double getHourlyPayRate() { return hourlyPayRate; }
    public void setHourlyPayRate(double hourlyPayRate) { this.hourlyPayRate = hourlyPayRate; }

    public double calculateWeeklyPay(double hoursWorked) {
        if (hoursWorked <= 40) {
            return hoursWorked * hourlyPayRate;
        } else {
            double overtime = hoursWorked - 40;
            return (40 * hourlyPayRate) + (overtime * hourlyPayRate * 1.5);
        }
    }

    public void displayWeeklyPay(double hoursWorked) {
        double totalPay = calculateWeeklyPay(hoursWorked);
        if (hoursWorked <= 40) {
            System.out.println(getFirstName() + " " + getLastName() +
                    ": Regular hours = " + hoursWorked +
                    ", Pay = $" + totalPay);
        } else {
            double overtime = hoursWorked - 40;
            double regularPay = 40 * hourlyPayRate;
            double overtimePay = overtime * hourlyPayRate * 1.5;
            System.out.println(getFirstName() + " " + getLastName() +
                    ": Regular hours = 40, Pay = $" + regularPay +
                    " | Overtime hours = " + overtime + ", Pay = $" + overtimePay +
                    " | Total = $" + totalPay);
        }
    }
    @Override
    public String toCSV() {
        return super.toCSV() + "," + hourlyPayRate;
    }

    @Override
    public String toXML() {
        return "<Worker>" + super.toXML() +
                "<HourlyPayRate>" + hourlyPayRate + "</HourlyPayRate></Worker>";
    }

    @Override
    public String toJSON() {
        return "{ \"Person\": " + super.toJSON() +
                ", \"HourlyPayRate\": " + hourlyPayRate + " }";
    }
}
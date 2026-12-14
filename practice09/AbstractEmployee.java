package semester1.practice09;

abstract class AbstractEmployee {
    private final int id;
    private final String name;
    protected final double taxRate;

    public AbstractEmployee(int id, String name, double taxRate) {
        this.id = id;
        this.name = name;
        this.taxRate = taxRate;
    }

    public abstract double calculateGrossSalary();

    public final double calculateNetSalary() {
        return calculateGrossSalary() * (1.0 - taxRate);
    }

    @Override
    public String toString() {
        return String.format("Emp#%d %s | Gross: %.2f | Net: %.2f",
                id, name, calculateGrossSalary(), calculateNetSalary());
    }
}
class SalariedEmployee extends AbstractEmployee {
    private final double monthlySalary;
    private final double bonus;

    public SalariedEmployee(int id, String name, double taxRate, double monthlySalary, double bonus) {
        super(id, name, taxRate);
        this.monthlySalary = monthlySalary;
        this.bonus = bonus;
    }

    @Override
    public double calculateGrossSalary() { return monthlySalary + bonus; }
}

class HourlyContractor extends AbstractEmployee {
    private final int hoursWorked;
    private final double hourlyRate;

    public HourlyContractor(int id, String name, double taxRate, int hoursWorked, double hourlyRate) {
        super(id, name, taxRate);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateGrossSalary() {
        if (hoursWorked <= 160) return hoursWorked * hourlyRate;
        int overtime = hoursWorked - 160;
        return (160 * hourlyRate) + (overtime * hourlyRate * 1.5);
    }
}

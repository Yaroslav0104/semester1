package semester1.practice10;

interface BonusEligible {
    double calculateQuarterBonus();
}
interface MedicalInsured {
    double getInsuranceCoverage();
}

abstract class AbstractWorker {
    private final String name;
    private final double baseSalary;

    public AbstractWorker(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public double getBaseSalary() { return baseSalary; }
}

class FullTimeDeveloper extends AbstractWorker implements BonusEligible, MedicalInsured {
    private final double bonus;
    private final double insurance;

    public FullTimeDeveloper(String name, double baseSalary, double bonus, double insurance) {
        super(name, baseSalary);
        this.bonus = bonus;
        this.insurance = insurance;
    }

    @Override
    public double calculateQuarterBonus() { return bonus; }
    @Override
    public double getInsuranceCoverage() { return insurance; }
}

class FopContractor extends AbstractWorker implements BonusEligible {
    private final double bonus;

    public FopContractor(String name, double baseSalary, double bonus) {
        super(name, baseSalary);
        this.bonus = bonus;
    }

    @Override
    public double calculateQuarterBonus() { return bonus; }
}

class InternStudent extends AbstractWorker {
    public InternStudent(String name, double baseSalary) { super(name, baseSalary); }
}

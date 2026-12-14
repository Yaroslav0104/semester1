package semester1.practice08;
import java.util.Arrays;

public class TeamLead extends Developer{
    private Developer[] teamMembers;
    private int memberCount;

    public TeamLead(String name, double salary, String programmingLanguage, int maxTeamSize) {
        super(name, salary, programmingLanguage);
        this.teamMembers = new Developer[maxTeamSize];
        this.memberCount = 0;
    }

    public void addTeamMember(Developer dev) {
        if (memberCount < teamMembers.length) {
            teamMembers[memberCount++] = dev;
        }
    }

    public double getTotalTeamBudget() {
        double total = getSalary();
        for (int i = 0; i < memberCount; i++) {
            total += teamMembers[i].getSalary();
        }
        return total;
    }

    @Override
    public String toString() {
        return "TeamLead{" + super.toString() + ", teamBudget=" + getTotalTeamBudget() +
                ", members=" + Arrays.toString(Arrays.copyOf(teamMembers, memberCount)) + "}";
    }
}
